// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.pigeon2;

import com.ctre.phoenix6.configs.Pigeon2FeaturesConfigs;

/** Add your docs here. */
public class Pigeon2FeauturesConfigurator extends Pigeon2FeaturesConfigs{

    public class Pigeon2FeaturesDefaultValues{
        public static final boolean compass = false;
        public static final boolean tempCompensation = true;
        public static final boolean noMotionCalibration = true;
    }

    public Pigeon2FeauturesConfigurator(){
        this(Pigeon2FeaturesDefaultValues.compass, Pigeon2FeaturesDefaultValues.tempCompensation, Pigeon2FeaturesDefaultValues.noMotionCalibration);
    }

    public Pigeon2FeauturesConfigurator(boolean compass, boolean tempCompensation, boolean noMotionCalibration){
        EnableCompass = compass;
        DisableTemperatureCompensation = !tempCompensation;
        DisableNoMotionCalibration = !noMotionCalibration;
    }

}
