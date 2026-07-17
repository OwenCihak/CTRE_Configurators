// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.pigeon2;

import static edu.wpi.first.units.Units.Degrees;

import com.ctre.phoenix6.configs.MountPoseConfigs;

import edu.wpi.first.units.AngleUnit;

/** Add your docs here. */
public class MountConfigurator extends MountPoseConfigs{

    public class MountDefaultValues{
        public static final double pitch = 0;
        public static final double yaw = 0;
        public static final double roll = 0;

        public static final AngleUnit unit = Degrees;
    }

    public MountConfigurator(){
        this(MountDefaultValues.yaw);
    }

    public MountConfigurator(double yaw){
        this(MountDefaultValues.pitch, yaw);
    }

    public MountConfigurator(double pitch, double yaw){
        this(pitch, yaw, MountDefaultValues.roll);
    }

    public MountConfigurator(double pitch, double yaw, double roll){
        this(MountDefaultValues.unit, pitch, yaw, roll);
    }

    public MountConfigurator(AngleUnit unit, double pitch, double yaw, double roll){
        MountPosePitch = unit.of(pitch).in(Degrees);
        MountPoseYaw = unit.of(yaw).in(Degrees);
        MountPoseRoll = unit.of(roll).in(Degrees);
    }

}
