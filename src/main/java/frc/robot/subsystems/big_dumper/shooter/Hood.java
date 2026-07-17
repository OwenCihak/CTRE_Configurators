// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.big_dumper.shooter;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Volts;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;
import frc.robot.utils.RobotLogger;
import frc.robot.utils.configurators.talonfx.CurrentConfigurator;
import frc.robot.utils.configurators.talonfx.FeedbackConfigurator;
import frc.robot.utils.configurators.talonfx.MotorOutputConfigurator;
import frc.robot.utils.configurators.talonfx.SoftwareLimitConfigurator;
import frc.robot.utils.configurators.talonfx.pid.controlPIDs.PositionPIDConfigurator;

public class Hood extends SubsystemBase {
  /** Creates a new Hood. */

  //Constants
    //CAN IDs
    public final static int motorID = 8;

    //Gear Ratios
    public final static double gearRatio = (81/1)*(15/2);

    //Positions
    public final static Angle maxAngle = Degrees.of(45);
    public final static Angle minAngle = Degrees.of(0);

    //PID
    public final static double G = 0;
    public final static double S = 0.35;
    public final static double P = 2.8;
    public final static double D = 0.28;
    public final static double I = 0;
    public final static GravityTypeValue gravityType = GravityTypeValue.Arm_Cosine;

    //Current Limits
    public final static Current stator = Amps.of(40);
    public final static Current supply = Amps.of(40);
    public final static Current supplyLower = Amps.of(20);

    //Zeroing
    public final static Voltage zeroingVoltage = Volts.of(-3);
    public final static Current zeroedCurrent = Amps.of(25);

  //Motors
  private final TalonFX motor;
  
  //Controls
  private final PositionVoltage control;

  //States
  private WantedState wantedState = WantedState.OFF;
  private CurrentState currentState = CurrentState.ZEROING;

  //Interp Tables
  private final InterpolatingDoubleTreeMap shootingInterp;

  private Distance distance = Meters.of(0);

  private final RobotContainer robot;

  //Wanted States
  public enum WantedState{
    OFF,
    SHOOT,
    FERRY,
    ZERO
  }

  //Current States
  public enum CurrentState{
    OFF,
    SHOOTING,
    FERRYING,
    ZEROING
  }

  public Hood(RobotContainer robot) {
    this.robot = robot;

    motor = new TalonFX(motorID);

    control = new PositionVoltage(Degrees.of(0));

    shootingInterp = new InterpolatingDoubleTreeMap();

    configureMotor();
    createShootingInterp();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    wantedState = determineState();
    currentState = handleStateTransitions();
    distance = robot.shooter.distanceFromGoal();
    applyStates();
    logData();
  }

  private void configureMotor(){
    TalonFXConfiguration configs = new TalonFXConfiguration();

    configs.MotorOutput = new MotorOutputConfigurator(InvertedValue.CounterClockwise_Positive, NeutralModeValue.Brake);
    configs.Feedback = new FeedbackConfigurator(gearRatio);
    configs.Slot0 = new PositionPIDConfigurator(G, S, P, D, I, gravityType).toSlot0();
    configs.CurrentLimits = new CurrentConfigurator(stator.in(Amps), supply.in(Amps), supplyLower.in(Amps));
    configs.SoftwareLimitSwitch = new SoftwareLimitConfigurator(maxAngle.in(Degrees), minAngle.in(Degrees));

    motor.getConfigurator().apply(configs);
  }

  private WantedState determineState(){
    if(robot.controller.getStart() && robot.controller.getBack()){
      return WantedState.ZERO;
    }
    else if(robot.controller.getRightTrigger()){
      if(robot.shooter.inNeutralZone()){
        return WantedState.FERRY;
      }
      else{
        return WantedState.SHOOT;
      }
    }
    else{
      return WantedState.OFF;
    }
  }

  private CurrentState handleStateTransitions(){
    if(isZeroed()){
      return CurrentState.ZEROING;
    }

    return switch (wantedState) {
      case OFF -> CurrentState.OFF;
      case SHOOT -> CurrentState.SHOOTING;
      case FERRY -> CurrentState.FERRYING;
      case ZERO -> CurrentState.ZEROING;
    };
  }

  private void applyStates(){
    switch (currentState) {
      case OFF -> motor.stopMotor();
      case SHOOTING -> motor.setControl(control.withPosition(Degrees.of(shootingInterp.get(distance.in(Meters)))));
      case FERRYING -> motor.setControl(control.withPosition(maxAngle));
      case ZEROING -> motor.setControl(new VoltageOut(zeroingVoltage));
    }
  }

  private void createShootingInterp(){
    //Key = Distance in Meters
    //Value = Output in Degrees
    shootingInterp.put(0.0, 2.0);
    shootingInterp.put(1.0, 4.5);
    shootingInterp.put(2.0, 7.0);
    shootingInterp.put(3.0, 10.0);
    shootingInterp.put(4.0, 13.0);
    shootingInterp.put(5.0, 17.0);
    shootingInterp.put(6.0, 22.0);
  } 

  private boolean isZeroed(){
    return motor.getStatorCurrent().getValue().in(Amps) > zeroedCurrent.in(Amps);
  }

  public boolean goodToShoot(){
    return Math.abs(control.getPositionMeasure().in(Degrees) - motor.getPosition().getValue().in(Degrees)) < 0.5;
  }

  private void logData(){
    RobotLogger.logString("Shooter/Hood/WantedState", wantedState.name());
    RobotLogger.logString("Shooter/Hood/CurrentState", currentState.name());    

    RobotLogger.logDouble("Shooter/Hood/Current Angle", motor.getPosition().getValue().in(Degrees));
    RobotLogger.logDouble("Shooter/Hood/Goal Angle", control.getPositionMeasure().in(Degrees));

    RobotLogger.logDouble("Shooter/Hood/Distance", distance.in(Meters));

    RobotLogger.logDouble("Shooter/Hood/Motor/StatorCurrent", motor.getStatorCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Shooter/Hood/Motor/SupplyCurent", motor.getSupplyCurrent().getValue().in(Amps));    
  }  

  public WantedState getWantedState(){
    return wantedState;
  }

  public CurrentState getCurrentState(){
    return currentState;
  }

}