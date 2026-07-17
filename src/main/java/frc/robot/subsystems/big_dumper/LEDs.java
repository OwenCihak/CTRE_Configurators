// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.big_dumper;

import com.ctre.phoenix6.configs.CANdleConfiguration;
import com.ctre.phoenix6.controls.SolidColor;
import com.ctre.phoenix6.hardware.CANdle;
import com.ctre.phoenix6.signals.RGBWColor;
import com.ctre.phoenix6.signals.StripTypeValue;

import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;
import frc.robot.utils.RobotLogger;
import frc.robot.utils.configurators.candle.LEDConfigurator;

public class LEDs extends SubsystemBase {
  /** Creates a new LEDSubsystem. */

  //Constants
    //CAN IDs
    public final static int id = 11;

    //LED Strip
    public final static int startIndex = 8;
    public final static int endIndex = 399;

  //LEDs
  private final CANdle leds;

  //Controls
  private final SolidColor control;

  //States
  private WantedState wantedState;
  private CurrentState currentState;

  private final RobotContainer robot;

  public enum WantedState{
    SHOOT_MODE,
    FERRY_MODE,
    GOOD_TO_SHOOT,
    BAD_TO_SHOOT,
  }
  
  public enum CurrentState{
    SHOOT_MODE,
    FERRY_MODE,
    GOOD_TO_SHOOT,
    BAD_TO_SHOOT,
  }

  public LEDs(RobotContainer robot) {
    this.robot = robot;

    leds = new CANdle(id);

    control = new SolidColor(startIndex, endIndex);
    
    configureLEDS();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    wantedState = determineState();
    currentState = handleStateTransitions();
    applyStates();
    logData();
  }

  private void configureLEDS(){
    CANdleConfiguration configs = new CANdleConfiguration();

    configs.LED = new LEDConfigurator(StripTypeValue.GRB);

    leds.getConfigurator().apply(configs);
  }

  private WantedState determineState(){
    if(robot.controller.getRightTrigger()){
      if(robot.shooter.goodToShoot()){
        return WantedState.GOOD_TO_SHOOT;
      }
      else{
        return WantedState.BAD_TO_SHOOT;
      }
    }
    else if(inNeutralZone()){
      return WantedState.FERRY_MODE;
    }
    else{
      return WantedState.SHOOT_MODE;
    }
  }

  private CurrentState handleStateTransitions(){
    return switch (wantedState) {
      case GOOD_TO_SHOOT -> CurrentState.GOOD_TO_SHOOT;
      case BAD_TO_SHOOT -> CurrentState.BAD_TO_SHOOT;
      case SHOOT_MODE -> CurrentState.SHOOT_MODE;
      case FERRY_MODE -> CurrentState.FERRY_MODE;
    };
  }

  private void applyStates(){
    switch (currentState) {
      case GOOD_TO_SHOOT -> leds.setControl(control.withColor(new RGBWColor(Color.kGreen)));
      case BAD_TO_SHOOT -> leds.setControl(control.withColor(new RGBWColor(Color.kRed)));
      case SHOOT_MODE -> leds.setControl(control.withColor(new RGBWColor(Color.kBlue)));
      case FERRY_MODE -> leds.setControl(control.withColor(new RGBWColor(Color.kPurple)));
    }
  }

  private boolean inNeutralZone(){
    return true;
  }

  private void logData(){
    RobotLogger.logString("LEDs/WantedState", wantedState.name());
    RobotLogger.logString("LEDs/CurrentState", currentState.name());
  }

  public WantedState getWantedState(){
    return wantedState;
  }

  public CurrentState getCurrentState(){
    return currentState;
  }

}