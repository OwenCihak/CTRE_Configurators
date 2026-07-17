// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.big_dumper.intake;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.RotationsPerSecond;
import static edu.wpi.first.units.Units.RotationsPerSecondPerSecond;
import static edu.wpi.first.units.Units.Second;

import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.CoastOut;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.signals.SensorDirectionValue;

import edu.wpi.first.units.AngularAccelerationUnit;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Velocity;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;
import frc.robot.utils.RobotLogger;
import frc.robot.utils.configurators.cancoder.MagnetSensorConfigurator;
import frc.robot.utils.configurators.talonfx.CurrentConfigurator;
import frc.robot.utils.configurators.talonfx.FeedbackConfigurator;
import frc.robot.utils.configurators.talonfx.MotionMagicConfigurator;
import frc.robot.utils.configurators.talonfx.MotorOutputConfigurator;
import frc.robot.utils.configurators.talonfx.SoftwareLimitConfigurator;
import frc.robot.utils.configurators.talonfx.pid.controlPIDs.MotionMagicPIDConfigurator;

public class Pivot extends SubsystemBase {
  /** Creates a new Pivot. */

  //Constants
    //CAN IDs
    public final static int motorID = 9;
    public final static int encoderID = 10;

    //Gear Ratios
    public final static double encoderToPivot = 1/1;
    public final static double motorToEncoder = 60/10;

    //Positions
    public final static Angle deployed = Degrees.of(0);
    public final static Angle retracted = Degrees.of(90);

    //PID
    public final static double G = 0.4;
    public final static double S = 0.2;
    public final static double V = 0.3;
    public final static double A = 0.22;
    public final static double P = 1.2;
    public final static double D = 0.12;
    public final static double I = 0;
    public final static GravityTypeValue gravityType = GravityTypeValue.Arm_Cosine;

    //MotionMagic
    public final static AngularVelocity velocity = RotationsPerSecond.of(80);
    public final static AngularAcceleration acceleration = RotationsPerSecondPerSecond.of(160);
    public final static Velocity<AngularAccelerationUnit> jerk = RotationsPerSecondPerSecond.per(Second).of(1600);

    //Current Limits
    public final static Current stator = Amps.of(40);
    public final static Current supply = Amps.of(40);
    public final static Current supplyLower = Amps.of(20);

    //Encoder
    public final static Angle magnetOffset = Degrees.of(13);
    public final static Angle discontinuityPoint = Degrees.of(0);
    public final static SensorDirectionValue direction = SensorDirectionValue.CounterClockwise_Positive;

    //Tolerance
    public final static Angle tolerance = Degrees.of(20);

  //Motors
  private final TalonFX motor;
  private final CANcoder encoder;

  //Controls
  private final MotionMagicVoltage control;

  //States
  private WantedState wantedState = WantedState.DEPLOY;
  private CurrentState currentState = CurrentState.OFF;

  private final RobotContainer robot;

  public enum WantedState{
    OFF,
    DEPLOY,
    RETRACT
  }

  public enum CurrentState{
    OFF,
    DEPLOYED,
    RETRACTED
  }

  public Pivot(RobotContainer robot) {
    this.robot = robot;

    motor = new TalonFX(motorID);
    encoder = new CANcoder(encoderID);

    control = new MotionMagicVoltage(Degrees.of(0));

    configureMotor();
    configureEncoder();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    wantedState = determineState();
    currentState = handleStateTransitions();
    applyStates();
    logData();

  }

  private void configureMotor(){
    TalonFXConfiguration configs = new TalonFXConfiguration();

    configs.MotorOutput = new MotorOutputConfigurator(InvertedValue.Clockwise_Positive, NeutralModeValue.Coast);
    configs.Feedback = new FeedbackConfigurator(motorToEncoder, encoderToPivot, FeedbackSensorSourceValue.FusedCANcoder, encoderID);
    configs.Slot0 = new MotionMagicPIDConfigurator(G, S, V, A, P, D, I, gravityType).toSlot0();
    configs.CurrentLimits = new CurrentConfigurator(stator.in(Amps), supply.in(Amps), supplyLower.in(Amps));
    configs.MotionMagic = new MotionMagicConfigurator(velocity.in(RotationsPerSecond),
                                                      acceleration.in(RotationsPerSecondPerSecond), 
                                                      jerk.in(RotationsPerSecondPerSecond.per(Second)));
    configs.SoftwareLimitSwitch = new SoftwareLimitConfigurator(retracted.in(Degrees), deployed.in(Degrees));

    motor.getConfigurator().apply(configs);
  }

  private void configureEncoder(){
    CANcoderConfiguration configs = new CANcoderConfiguration();

    configs.MagnetSensor = new MagnetSensorConfigurator(discontinuityPoint.in(Degrees), magnetOffset.in(Degrees), direction);

    encoder.getConfigurator().apply(configs);
  }

  private WantedState determineState(){
    boolean isDeployed = Math.abs(motor.getPosition().getValue().in(Degrees) - control.getPositionMeasure().in(Degrees)) < tolerance.in(Degrees);

    if(robot.controller.getLeftTrigger() || robot.controller.getRightBumper()){
      return WantedState.DEPLOY;
    }
    else if(robot.controller.getLeftBumper()){
      return WantedState.RETRACT;
    }
    else if(wantedState == WantedState.DEPLOY && isDeployed){
      return WantedState.OFF;
    }
    else{
      return wantedState;
    }
  }

  private CurrentState handleStateTransitions(){
    return switch (wantedState) {
      case OFF -> CurrentState.OFF;
      case DEPLOY -> CurrentState.DEPLOYED;
      case RETRACT -> CurrentState.RETRACTED;
    };
  }

  private void applyStates(){
    switch (currentState) {
      case OFF -> motor.setControl(new CoastOut());
      case DEPLOYED -> motor.setControl(control.withPosition(deployed));
      case RETRACTED -> motor.setControl(control.withPosition(retracted));
    }
  }

  private void logData(){
    RobotLogger.logString("Intake/Pivot/WantedState", wantedState.name());
    RobotLogger.logString("Intake/Pivot/CurrentState", currentState.name());

    RobotLogger.logDouble("Intake/Pivot/Current Angle", motor.getPosition().getValue().in(Degrees));
    RobotLogger.logDouble("Intake/Pivot/Goal Position", control.getPositionMeasure().in(Degrees));

    RobotLogger.logDouble("Intake/Pivot/Motor/StatorCurrent", motor.getStatorCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Intake/Pivot/Motor/SupplyCurent", motor.getSupplyCurrent().getValue().in(Amps));    

  }

  public WantedState getWantedState(){
    return wantedState;
  }

  public CurrentState getCurrentState(){
    return currentState;
  }

}