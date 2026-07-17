// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.big_dumper;

import static edu.wpi.first.units.Units.Meters;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;
import frc.robot.subsystems.big_dumper.shooter.Drum;
import frc.robot.subsystems.big_dumper.shooter.Feeder;
import frc.robot.subsystems.big_dumper.shooter.Hood;

public class Shooter extends SubsystemBase {
  /** Creates a new Shooter. */

  //Systems
  public final Drum drum;
  public final Hood hood;
  public final Feeder feeder;

  public Shooter(RobotContainer robot) {
    drum = new Drum(robot);
    hood = new Hood(robot);
    feeder = new Feeder(robot);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public boolean goodToShoot(){
    return drum.goodToShoot() && hood.goodToShoot();
  }

  //some bs
  public boolean inNeutralZone(){
    Pose2d botPose = new Pose2d();

    return botPose.getMeasureX().in(Meters) > 0;
  }

  public Pose2d determineGoal(){
    return new Pose2d();
  }

  public Distance distanceFromGoal(){
    Pose2d botPose = new Pose2d();

    return Meters.of(botPose.getTranslation().getDistance(determineGoal().getTranslation()));
  }

}