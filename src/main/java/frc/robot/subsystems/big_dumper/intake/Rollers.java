// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.big_dumper.intake;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Volts;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;
import frc.robot.utils.RobotLogger;
import frc.robot.utils.configurators.talonfx.CurrentConfigurator;
import frc.robot.utils.configurators.talonfx.FeedbackConfigurator;
import frc.robot.utils.configurators.talonfx.MotorOutputConfigurator;

public class Rollers extends SubsystemBase {
  /** Creates a new Rollers. */

  //Constants
    //CAN IDs
    public final static int mainMotorID = 4;
    public final static int followerID = 5;

    //Motor Alignments
    public final static MotorAlignmentValue followerAlignment = MotorAlignmentValue.Opposed;

    //Gear Ratios
    public final static double gearRatio = 4/1;

    //Current Limits
    public final static Current stator = Amps.of(120);
    public final static Current supply = Amps.of(40);
    public final static Current supplyLower = Amps.of(20);

    //Intaking Voltage
    public final static Voltage intakingVoltage = Volts.of(12);

    //Jammed Current
    public final static Current jammedCurrent = Amps.of(100);
  
  //Motors
  private final TalonFX mainMotor;
  private final TalonFX follower;

  //Controls
  private final VoltageOut control;

  //States
  private WantedState wantedState = WantedState.INTAKE;
  private CurrentState currentState = CurrentState.OFF;

  //Jammed Timer
  private final Timer timer;

  private final RobotContainer robot;

  //Wanted States
  public enum WantedState{
    OFF,
    INTAKE,
    OUTTAKE
  }

  //Current States
  public enum CurrentState{
    OFF,
    INTAKING,
    OUTTAKING
  }

  public Rollers(RobotContainer robot) {
    this.robot = robot;

    mainMotor = new TalonFX(mainMotorID);
    follower = new TalonFX(followerID);

    control = new VoltageOut(Volts.of(0));

    timer = new Timer();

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

    configs.MotorOutput = new MotorOutputConfigurator(InvertedValue.Clockwise_Positive, NeutralModeValue.Coast);
    configs.Feedback = new FeedbackConfigurator(gearRatio);
    configs.CurrentLimits = new CurrentConfigurator(stator.in(Amps), supply.in(Amps), supplyLower.in(Amps));

    mainMotor.getConfigurator().apply(configs);
  }

  private void configureFollower(){
    follower.setControl(new Follower(mainMotorID, followerAlignment));
  }

  private WantedState determineState(){
    if(robot.controller.getRightBumper()){
      return WantedState.OUTTAKE;
    }
    else if(robot.controller.getLeftTrigger()){
      return WantedState.INTAKE;
    }
    else if(robot.controller.getLeftBumper()){
      return WantedState.OFF;
    }
    else{
      return wantedState;
    }
  }

  private CurrentState handleStateTransitions(){
    if(isJammed()){
      return CurrentState.OUTTAKING;
    }

    return switch (wantedState) {
      case OFF -> CurrentState.OFF;
      case INTAKE -> CurrentState.INTAKING;
      case OUTTAKE -> CurrentState.OUTTAKING;
    };
  }

  private void applyStates(){
    switch (currentState) {
      case OFF -> mainMotor.stopMotor();
      case INTAKING -> mainMotor.setControl(control.withOutput(intakingVoltage));
      case OUTTAKING -> mainMotor.setControl(control.withOutput(intakingVoltage.unaryMinus()));
    }
  }

  private boolean isJammed(){
    if(mainMotor.getStatorCurrent().getValue().in(Amps) > jammedCurrent.in(Amps)){
      timer.restart();
      return true;
    }
    else if(timer.get() < 0.25 && timer.isRunning()){
      return true;
    }
    else{
      timer.stop();
      return false;
    }
 }

  private void logData(){
    RobotLogger.logString("Intake/Rollers/WantedState", wantedState.name());
    RobotLogger.logString("Intake/Rollers/CurrentState", currentState.name());

    RobotLogger.logDouble("Intake/Rollers/MainMotor/StatorCurrent", mainMotor.getStatorCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Intake/Rollers/MainMotor/SupplyCurent", mainMotor.getSupplyCurrent().getValue().in(Amps));    
    RobotLogger.logDouble("Intake/Rollers/Follower/StatorCurrent", follower.getStatorCurrent().getValue().in(Amps));
    RobotLogger.logDouble("Intake/Rollers/Follower/SupplyCurent", follower.getSupplyCurrent().getValue().in(Amps));
  }

  public WantedState getWantedState(){
    return wantedState;
  }

  public CurrentState getCurrentState(){
    return currentState;
  }

}