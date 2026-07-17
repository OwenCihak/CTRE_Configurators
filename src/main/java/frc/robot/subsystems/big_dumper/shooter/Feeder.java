// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.big_dumper.shooter;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.RotationsPerSecond;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;
import frc.robot.utils.RobotLogger;
import frc.robot.utils.configurators.talonfx.CurrentConfigurator;
import frc.robot.utils.configurators.talonfx.FeedbackConfigurator;
import frc.robot.utils.configurators.talonfx.MotorOutputConfigurator;
import frc.robot.utils.configurators.talonfx.pid.controlPIDs.VelocityPIDConfigurator;

public class Feeder extends SubsystemBase {
  /** Creates a new Feeder. */

  //Constants
    //CAN IDs
    public final static int mainMotorID = 6;
    public final static int followerID = 7;

    //Motor Alignments
    public final static MotorAlignmentValue followerAlignment = MotorAlignmentValue.Aligned;

    //Gear Ratios
    public final static double gearRatio = 1/1;

    //Feeding Speed
    public final static AngularVelocity feedingSpeed = RotationsPerSecond.of(50);

    //Jammed Current
    public final static Current jammedCurrent = Amps.of(40);

    //PID
    public final static double S = 0.1;
    public final static double V = 0.25;
    public final static double P = 0.9;
    public final static double D = 0.08;
    public final static double I = 0;

    //Current Limits
    public final static Current stator = Amps.of(60);
    public final static Current supply = Amps.of(40);
    public final static Current supplyLower = Amps.of(20);

  //Motors
  private final TalonFX mainMotor;
  private final TalonFX follower;

  //Controls
  private final VelocityVoltage control;

  //States
  private WantedState wantedState = WantedState.OFF;
  private CurrentState currentState = CurrentState.OFF;

  private final RobotContainer robot;

  //Wanted States
  public enum WantedState{
    OFF,
    FEED,
    REVERSE
  }

  //Current States
  public enum CurrentState{
    OFF,
    FEEDING,
    REVERSING
  }

  public Feeder(RobotContainer robot) {
    this.robot = robot;

    mainMotor = new TalonFX(mainMotorID);
    follower = new TalonFX(followerID);

    control  = new VelocityVoltage(RotationsPerSecond.of(0));

    configureMainMotor();
    configureFollower();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    wantedState = determineState();
    currentState = handleStateTransitions();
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

  private void configureFollower(){
    follower.setControl(new Follower(mainMotorID, followerAlignment));
  } 

  private WantedState determineState(){
    if(robot.controller.getRightBumper()){
      return WantedState.REVERSE;
    }
    else if(robot.controller.getRightTrigger()){
      return WantedState.FEED;
    }
    else{
      return WantedState.OFF;
    }
  }

  private CurrentState handleStateTransitions(){
    if(isJammed()){
      return CurrentState.REVERSING;
    }
    if(robot.shooter.goodToShoot()){
      return CurrentState.OFF;
    }

    return switch (wantedState) {
      case OFF -> CurrentState.OFF;
      case FEED -> CurrentState.FEEDING;
      case REVERSE -> CurrentState.REVERSING;
    };
  }

  private void applyStates(){
    switch (currentState) {
      case OFF -> mainMotor.stopMotor();
      case FEEDING -> mainMotor.setControl(control.withVelocity(feedingSpeed));
      case REVERSING -> mainMotor.setControl(control.withVelocity(feedingSpeed.unaryMinus()));
    }
  }

  private boolean isJammed(){
    return mainMotor.getStatorCurrent().getValue().in(Amps) > jammedCurrent.in(Amps);
  }

  private void logData(){
    RobotLogger.logString("Shooter/Feeder/WantedState", wantedState.name());
    RobotLogger.logString("Shooter/Feeder/CurrentState", currentState.name());    

    RobotLogger.logDouble("Shooter/Feeder/Current RPS", mainMotor.getVelocity().getValue().in(RotationsPerSecond));
    RobotLogger.logDouble("Shooter/Feeder/Goal RPS", control.getVelocityMeasure().in(RotationsPerSecond));

    RobotLogger.logDouble("Shooter/Feeder/MainMotor/StatorCurrent", mainMotor.getStatorCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Shooter/Feeder/MainMotor/SupplyCurent", mainMotor.getSupplyCurrent().getValue().in(Amps));    
    RobotLogger.logDouble("Shooter/Feeder/Follower/StatorCurrent", follower.getStatorCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Shooter/Feeder/Follower/SupplyCurent", follower.getSupplyCurrent().getValue().in(Amps));
  }

  public WantedState getWantedState(){
    return wantedState;
  }

  public CurrentState getCurrentState(){
    return currentState;
  }

}