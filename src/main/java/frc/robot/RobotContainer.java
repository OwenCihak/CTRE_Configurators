// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.big_dumper.Climber;
import frc.robot.subsystems.big_dumper.Intake;
import frc.robot.subsystems.big_dumper.LEDs;
import frc.robot.subsystems.big_dumper.Shooter;
import frc.robot.utils.Controller;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...

  //LEDs
  public final LEDs leds = new LEDs(this);
  //Shooter
  public final Shooter shooter = new Shooter(this);
  //Intake
  public final Intake intake = new Intake(this);
  //Climber
  public final Climber climber = new Climber(this);

  public final Controller controller = new Controller(0);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {}

}