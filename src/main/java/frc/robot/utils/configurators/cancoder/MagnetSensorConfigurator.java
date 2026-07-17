// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.cancoder;

import static edu.wpi.first.units.Units.Rotations;

import com.ctre.phoenix6.configs.MagnetSensorConfigs;
import com.ctre.phoenix6.signals.SensorDirectionValue;

import edu.wpi.first.units.AngleUnit;

/** Automatic assigner for MagnetSensorConfigs */
public class MagnetSensorConfigurator extends MagnetSensorConfigs{

    public class MagnetSensorDefaultValues{
        public static final double discontinuityPoint = 0;
        public static final double offset = 0;

        public static final SensorDirectionValue direction = SensorDirectionValue.CounterClockwise_Positive;

        public static final AngleUnit unit = Rotations;
    }

    public MagnetSensorConfigurator(){
        this(0, 0);
    }

    public MagnetSensorConfigurator(double discontinuityPoint, double offset){
        this(discontinuityPoint, offset, SensorDirectionValue.CounterClockwise_Positive);
    }

    public MagnetSensorConfigurator(double discontinuityPoint, double offset, SensorDirectionValue direction){
        this(Rotations, discontinuityPoint, offset, direction);
    }

    public MagnetSensorConfigurator(AngleUnit unit, double discontinuityPoint, double offset, SensorDirectionValue direction){
        AbsoluteSensorDiscontinuityPoint = unit.of(discontinuityPoint).in(Rotations);
        MagnetOffset = unit.of(offset).in(Rotations);
        SensorDirection = direction;
    }

}
