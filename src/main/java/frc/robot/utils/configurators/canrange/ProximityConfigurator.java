// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.canrange;

import static edu.wpi.first.units.Units.Meters;

import com.ctre.phoenix6.configs.ProximityParamsConfigs;

import edu.wpi.first.units.DistanceUnit;

/** Add your docs here. */
public class ProximityConfigurator extends ProximityParamsConfigs{

    public class ProximityDefaultValues{
        public static final double threshold = 0.4;
        public static final double hysteresis = 0.01;
        public static final double minSignalStrength = 2500;
        
        public static final DistanceUnit unit = Meters;
    }

    public ProximityConfigurator(){
        this(ProximityDefaultValues.threshold, ProximityDefaultValues.hysteresis);
    }

    public ProximityConfigurator(double threshold, double hysteresis){
        this(ProximityDefaultValues.unit, threshold, hysteresis);
    }

    public ProximityConfigurator(DistanceUnit unit, double threshold, double hysteresis){
        this(unit, threshold, hysteresis, ProximityDefaultValues.minSignalStrength);
    }

    public ProximityConfigurator(DistanceUnit unit, double threshold, double hysteresis, double minSignalStrength){
        MinSignalStrengthForValidMeasurement = minSignalStrength;
        ProximityThreshold = unit.of(threshold).in(Meters);
        ProximityHysteresis = unit.of(hysteresis).in(Meters);
    }

}
