// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.big_dumper;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;
import frc.robot.subsystems.big_dumper.intake.Pivot;
import frc.robot.subsystems.big_dumper.intake.Rollers;

public class Intake extends SubsystemBase {
  /** Creates a new Intake. */

  //Systems
  public final Rollers rollers;
  public final Pivot pivot;

  public Intake(RobotContainer robot) {
    rollers = new Rollers(robot);
    pivot = new Pivot(robot);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
  
}