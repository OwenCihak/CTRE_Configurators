// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.candle;

import com.ctre.phoenix6.configs.LEDConfigs;
import com.ctre.phoenix6.signals.LossOfSignalBehaviorValue;
import com.ctre.phoenix6.signals.StripTypeValue;

/** Automatic assigner for LEDConfigs */
public class LEDConfigurator extends LEDConfigs{

    public class LEDDefaultValues{
        public static final double scalar = 1;

        public static final StripTypeValue stripType = StripTypeValue.GRB;
        public static final LossOfSignalBehaviorValue lossOfSignal = LossOfSignalBehaviorValue.KeepRunning;
    }

    public LEDConfigurator(){
        this(LEDDefaultValues.stripType);
    }

    public LEDConfigurator(StripTypeValue stripType){
        this(LEDDefaultValues.scalar, stripType);
    }

    public LEDConfigurator(double scalar){
        this(scalar, LEDDefaultValues.stripType);
    }

    public LEDConfigurator(double scalar, StripTypeValue stripType){
        this(scalar, stripType, LEDDefaultValues.lossOfSignal);
    }

    public LEDConfigurator(double scalar, StripTypeValue stripType, LossOfSignalBehaviorValue lossOfSignal){
        BrightnessScalar = scalar;
        StripType = stripType;
        LossOfSignalBehavior = lossOfSignal;
    }

}