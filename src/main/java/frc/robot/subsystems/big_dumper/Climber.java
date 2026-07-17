// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.big_dumper;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Rotations;
import static edu.wpi.first.units.Units.Volts;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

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

public class Climber extends SubsystemBase {
  /** Creates a new Climber. */

  //Constants
    //CAN IDs
    public final static int id = 12;

    //Gear Ratios
    public final static double gearRatio = 100/1;

    //Positions
    public final static Distance up = Inches.of(8); //travel distance
    public final static Distance down = Inches.of(0); //travel distance

    //Current Limits
    public final static Current stator = Amps.of(75);
    public final static Current supply = Amps.of(40);
    public final static Current supplyLower = Amps.of(20);

    //Climber Voltage
    public final static Voltage voltage = Volts.of(12);

    //Wheel Radius
    public final static double wheelRadius = 1;

  //Motors
  private final TalonFX motor;

  //Controls
  private final VoltageOut control;

  //States
  private WantedState wantedState = WantedState.DOWN;
  private CurrentState currentState = CurrentState.DOWN;

  private final RobotContainer robot;

  public enum WantedState{
    UP,
    DOWN
  }

  public enum CurrentState{
    UP,
    DOWN,
    GOING_UP,
    GOING_DOWN
  }

  public Climber(RobotContainer robot) {
    this.robot = robot;

    motor = new TalonFX(id);

    control = new VoltageOut(Volts.of(0));

    configureMotor();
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

    configs.MotorOutput = new MotorOutputConfigurator(InvertedValue.CounterClockwise_Positive, NeutralModeValue.Brake);
    configs.Feedback = new FeedbackConfigurator(gearRatio);
    configs.CurrentLimits = new CurrentConfigurator(stator.in(Amps), supply.in(Amps), supplyLower.in(Amps));

    motor.getConfigurator().apply(configs);
  }

  private WantedState determineState(){
    if(robot.controller.getUpDPad()){
      return WantedState.UP;
    }
    else if(robot.controller.getDownDPad()){
      return WantedState.DOWN;
    }
    else{
      return wantedState;
    }
  }

  private CurrentState handleStateTransitions(){
    return switch (wantedState) {
      case UP -> atGoal(up, 0.1) ? CurrentState.UP : CurrentState.GOING_UP;
      case DOWN -> atGoal(down, 0.1) ? CurrentState.DOWN : CurrentState.GOING_DOWN;
    };
  }

  private void applyStates(){
    switch (currentState) {
      case UP -> motor.stopMotor();
      case DOWN -> motor.stopMotor();
      case GOING_UP -> motor.setControl(control.withOutput(voltage));
      case GOING_DOWN -> motor.setControl(control.withOutput(voltage.unaryMinus()));
    }
  }

  private void logData(){
    RobotLogger.logString("Climber/WantedState", wantedState.name());
    RobotLogger.logString("Climber/CurrentState", currentState.name());

    RobotLogger.logDouble("Climber/Extension", rotationsToMeters(motor.getPosition().getValue()).magnitude());
  }

  public Angle distanceToRotations(Distance distance){
    return Rotations.of(distance.in(Meters)/(2*Math.PI*wheelRadius));
  }

  public Distance rotationsToMeters(Angle rotations){
    return Meters.of(rotations.magnitude()*2*Math.PI*wheelRadius);
  }

  public boolean atGoal(Distance goal, double tolerance){
    return Math.abs(motor.getPosition().getValue().magnitude() - distanceToRotations(goal).magnitude()) < tolerance;
  }

}