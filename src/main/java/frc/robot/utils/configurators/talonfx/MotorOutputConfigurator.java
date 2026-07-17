// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

/** Automatic assigner for MotorOutputConfigs */
public class MotorOutputConfigurator extends MotorOutputConfigs{

    public class OutputDefaultValues{
        public static final double peakForwardDutyCyle = 1;
        public static final double peakReverseDutyCycle = -1;

        public static final InvertedValue invert = InvertedValue.CounterClockwise_Positive;

        public static final NeutralModeValue neutralMode = NeutralModeValue.Coast;
    }

    /**
     * Configurator for MotorOutputConfigs. All values are set to default.
     */
    public MotorOutputConfigurator(){
        this(OutputDefaultValues.invert, OutputDefaultValues.neutralMode);
    }

    /**
     * Configurator for MotorOutputConfigs. PeakForward and PeakReverse DutyCycles are set to default values. 
     * Invert is set to CounterClockwise_Positive.
     * @param neutralMode
     */
    public MotorOutputConfigurator(NeutralModeValue neutralMode){
        this(OutputDefaultValues.invert, neutralMode);
    }

    /**
     * Configurator for MotorOutputConfigs. PeakForward and PeakReverse DutyCycles are set to default values. 
     * NeutralMode is set to Coast
     * @param invert
     */
    public MotorOutputConfigurator(InvertedValue invert){
        this(invert, OutputDefaultValues.neutralMode);
    }

    /**
     * Configurator for MotorOutputConfigs. PeakForward and PeakReverse DutyCycles are set to default values.
     * @param invert Inverted Value
     * @param neutralMode NeutralMode Value
     */
    public MotorOutputConfigurator(InvertedValue invert, NeutralModeValue neutralMode){
        this(invert, neutralMode, OutputDefaultValues.peakForwardDutyCyle, OutputDefaultValues.peakReverseDutyCycle);
    }

    /**
     * Configurator for MotorOutputConfigs.
     * @param invert Inverted Value
     * @param neutralMode NeutralMode Value
     * @param peakForwardDutyCyle Highest Possible Percent Output
     * @param peakReverseDutyCycle Lowest Possible Percent Output
     */
    public MotorOutputConfigurator(InvertedValue invert, NeutralModeValue neutralMode, 
                              double peakForwardDutyCyle, double peakReverseDutyCycle){
        Inverted = invert;
        NeutralMode = neutralMode;
        PeakForwardDutyCycle = peakForwardDutyCyle;
        PeakReverseDutyCycle = peakReverseDutyCycle;
    }

}
