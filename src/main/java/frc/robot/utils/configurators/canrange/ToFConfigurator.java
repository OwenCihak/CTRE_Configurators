// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.canrange;

import static edu.wpi.first.units.Units.Hertz;

import com.ctre.phoenix6.configs.ToFParamsConfigs;
import com.ctre.phoenix6.signals.UpdateModeValue;

import edu.wpi.first.units.FrequencyUnit;

/** Add your docs here. */
public class ToFConfigurator extends ToFParamsConfigs{

    public class ToFDefaultValues{
        public static final double updateFrequency = 50;

        public static final UpdateModeValue updateMode = UpdateModeValue.ShortRange100Hz;
        
        public static final FrequencyUnit unit = Hertz;
    }

    public ToFConfigurator(){
        this(ToFDefaultValues.updateMode);
    }

    public ToFConfigurator(UpdateModeValue updateMode){
        this(ToFDefaultValues.updateFrequency, updateMode);
    }
    
    public ToFConfigurator(double updateFrequency, UpdateModeValue updateMode){
        this(ToFDefaultValues.unit, updateFrequency, updateMode);
    }

    public ToFConfigurator(FrequencyUnit unit, double updateFrequency, UpdateModeValue updateMode){
        UpdateFrequency = unit.of(updateFrequency).in(Hertz);
        UpdateMode = updateMode;
    }

}
