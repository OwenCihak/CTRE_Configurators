// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.big_dumper.shooter;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.RotationsPerSecond;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.CoastOut;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;
import frc.robot.utils.RobotLogger;
import frc.robot.utils.configurators.talonfx.CurrentConfigurator;
import frc.robot.utils.configurators.talonfx.FeedbackConfigurator;
import frc.robot.utils.configurators.talonfx.MotorOutputConfigurator;
import frc.robot.utils.configurators.talonfx.pid.controlPIDs.VelocityPIDConfigurator;

public class Drum extends SubsystemBase {
  /** Creates a new Drum. */

  //Constants
    //CAN IDs
    public final static int mainMotorID = 0;
    public final static int follower1ID = 1;
    public final static int follower2ID = 2;
    public final static int follower3ID = 3;

    //Motor Alignments
    public final static MotorAlignmentValue follower1Aligment = MotorAlignmentValue.Aligned;
    public final static MotorAlignmentValue follower2Aligment = MotorAlignmentValue.Aligned;
    public final static MotorAlignmentValue follower3Aligment = MotorAlignmentValue.Opposed;

    //Gear Ratios
    public final static double gearRatio = 1/1;

    //PID
    public final static double S = 0.1;
    public final static double V = 0.25;
    public final static double P = 0.65;
    public final static double D = 0.06;
    public final static double I = 0;

    //Current Limits
    public final static Current stator = Amps.of(120);
    public final static Current supply = Amps.of(40);
    public final static Current supplyLower = Amps.of(20);

  //Motors
  private final TalonFX mainMotor;
  private final TalonFX follower1;
  private final TalonFX follower2;
  private final TalonFX follower3;

  //Controls
  private final VelocityVoltage control;

  //States
  private WantedState wantedState = WantedState.OFF;
  private CurrentState currentState = CurrentState.OFF;

  //Interp Tables
  private final InterpolatingDoubleTreeMap shootingInterp;
  private final InterpolatingDoubleTreeMap ferryingInterp;

  private Distance distance = Meters.of(0);

  private final RobotContainer robot;

  //Wanted States
  public enum WantedState{
    OFF,
    SHOOT,
    FERRY
  }

  //Current States
  public enum CurrentState{
    OFF,
    SHOOTING,
    FERRYING
  }

  public Drum(RobotContainer robot) {
    this.robot = robot;

    mainMotor = new TalonFX(mainMotorID);
    follower1 = new TalonFX(follower1ID);
    follower2 = new TalonFX(follower2ID);
    follower3 = new TalonFX(follower3ID);

    control = new VelocityVoltage(RotationsPerSecond.of(0));

    shootingInterp = new InterpolatingDoubleTreeMap();
    ferryingInterp = new InterpolatingDoubleTreeMap();

    configureMainMotor();
    configureFollowers();
    createShootingInterp();
    createFerryingInterp();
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

  private void configureMainMotor(){
    TalonFXConfiguration configs = new TalonFXConfiguration();

    configs.MotorOutput = new MotorOutputConfigurator(InvertedValue.CounterClockwise_Positive, NeutralModeValue.Coast);
    configs.Feedback = new FeedbackConfigurator(gearRatio);
    configs.Slot0 = new VelocityPIDConfigurator(S, V, P, D, I).toSlot0();
    configs.CurrentLimits = new CurrentConfigurator(stator.in(Amps), supply.in(Amps), supplyLower.in(Amps));

    mainMotor.getConfigurator().apply(configs);
  }

  private void configureFollowers(){
    follower1.setControl(new Follower(mainMotorID, follower1Aligment));
    follower2.setControl(new Follower(mainMotorID, follower2Aligment));
    follower3.setControl(new Follower(mainMotorID, follower3Aligment));
  }

  private WantedState determineState(){
    if(robot.controller.getRightTrigger()){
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
    return switch (wantedState){
      case OFF -> CurrentState.OFF;
      case SHOOT -> CurrentState.SHOOTING;
      case FERRY -> CurrentState.FERRYING;
    };
  }

  private void applyStates(){
    switch (currentState) {
      case OFF -> mainMotor.setControl(new CoastOut());
      case SHOOTING -> mainMotor.setControl(control.withVelocity(RotationsPerSecond.of(shootingInterp.get(distance.in(Meters)))));
      case FERRYING -> mainMotor.setControl(control.withVelocity(RotationsPerSecond.of(ferryingInterp.get(distance.in(Meters)))));
    }
  }

  private void createShootingInterp(){
    //Key = Distance in Meters
    //Value = Output in RPS
    shootingInterp.put(0.0, 40.0);
    shootingInterp.put(1.0, 45.0);
    shootingInterp.put(2.0, 50.0);
    shootingInterp.put(3.0, 56.0);
    shootingInterp.put(4.0, 61.0);
    shootingInterp.put(5.0, 66.0);
    shootingInterp.put(6.0, 72.0);
  }  
  
  private void createFerryingInterp(){
    //Key = Distance in Meters
    //Value = Output in RPS
    ferryingInterp.put(0.0, 30.0);
    ferryingInterp.put(1.0, 35.0);
    ferryingInterp.put(2.0, 41.0);
    ferryingInterp.put(3.0, 46.0);
    ferryingInterp.put(4.0, 51.0);
    ferryingInterp.put(5.0, 56.0);
    ferryingInterp.put(6.0, 61.5);
    ferryingInterp.put(7.0, 67.0);
    ferryingInterp.put(8.0, 73.0);
    ferryingInterp.put(9.0, 79.0);
    ferryingInterp.put(10.0, 85.0);
    ferryingInterp.put(11.0, 90.0);
  }

  public boolean goodToShoot(){
    return Math.abs(mainMotor.getVelocity().getValue().in(RotationsPerSecond) - control.getVelocityMeasure().in(RotationsPerSecond)) < 2.5;
    
  }

  private void logData(){
    RobotLogger.logString("Shooter/Drum/WantedState", wantedState.name());
    RobotLogger.logString("Shooter/Drum/CurrentState", currentState.name());    

    RobotLogger.logDouble("Shooter/Drum/Current RPS", mainMotor.getVelocity().getValue().in(RotationsPerSecond));
    RobotLogger.logDouble("Shooter/Drum/Goal RPS", control.getVelocityMeasure().in(RotationsPerSecond));

    RobotLogger.logDouble("Shooter/Drum/Distance", distance.in(Meters));

    RobotLogger.logDouble("Shooter/Drum/MainMotor/StatorCurrent", mainMotor.getStatorCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Shooter/Drum/MainMotor/SupplyCurent", mainMotor.getSupplyCurrent().getValue().in(Amps));    
    RobotLogger.logDouble("Shooter/Drum/Follower1/StatorCurrent", follower1.getStatorCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Shooter/Drum/Follower1/SupplyCurent", follower1.getSupplyCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Shooter/Drum/Follower2/StatorCurrent", follower2.getStatorCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Shooter/Drum/Follower2/SupplyCurent", follower2.getSupplyCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Shooter/Drum/Follower3/StatorCurrent", follower3.getStatorCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Shooter/Drum/Follower3/SupplyCurent", follower3.getSupplyCurrent().getValue().in(Amps));
  }

  public WantedState getWantedState(){
    return wantedState;
  }

  public CurrentState getCurrentState(){
    return currentState;
  }

}