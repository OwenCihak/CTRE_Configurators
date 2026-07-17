// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import static edu.wpi.first.units.Units.Rotations;

import com.ctre.phoenix6.configs.SoftwareLimitSwitchConfigs;

import edu.wpi.first.units.AngleUnit;

/** Add your docs here. */
public class SoftwareLimitConfigurator extends SoftwareLimitSwitchConfigs{

    public class SoftwareLimitDefaultValues{
        public static final boolean forwardLimitEnabled = false;
        public static final boolean reverseLimitEnabled = false;

        public static final double forwardLimit = 0;
        public static final double reverseLimit = 0;

        public static final AngleUnit unit = Rotations;
    }

    /**
     * Configurator for Phoenix 6 SoftwareLimitSwitchConfigs. Sets all values to default and Disables Software Limits.
     */
    public SoftwareLimitConfigurator(){
        this(SoftwareLimitDefaultValues.forwardLimitEnabled, SoftwareLimitDefaultValues.forwardLimit, 
             SoftwareLimitDefaultValues.reverseLimitEnabled, SoftwareLimitDefaultValues.reverseLimit);
    }

    /**
     * Configurator for Phoenix 6 SoftwareLimitSwitchConfigs. Automatically enables Software Limits. Sets Unit to Rotations.
     * @param forwardLimit Forward Limit Switch
     * @param reverseLimit Reverse Limit Switch
     */
    public SoftwareLimitConfigurator(double forwardLimit, double reverseLimit){
        this(true, forwardLimit, true, reverseLimit);
    }

    /**
     * Configurator for Phoenix 6 SoftwareLimitSwitchConfigs. Sets Unit to Rotations.
     * @param forwardLimitEnabled Enables Forward Limit Switch
     * @param forwardLimit Forward Limit Switch
     * @param reverseLimitEnabled Enables Reverse Limit Switch
     * @param reverseLimit Reverse Limit Switch
     */
    public SoftwareLimitConfigurator(boolean forwardLimitEnabled, double forwardLimit, 
                                     boolean reverseLimitEnabled, double reverseLimit){
        this(SoftwareLimitDefaultValues.unit, forwardLimitEnabled, forwardLimit, reverseLimitEnabled, reverseLimit);
    }

    /**
     * Configurator for Phoenix 6 SoftwareLimitSwitchConfigs.
     * @param unit Angle Unit
     * @param forwardLimitEnabled Enables Forward Limit Switch
     * @param forwardLimit Forward Limit Switch
     * @param reverseLimitEnabled Enables Reverse Limit Switch
     * @param reverseLimit Reverse Limit Switch
     */
    public SoftwareLimitConfigurator(AngleUnit unit, boolean forwardLimitEnabled, double forwardLimit,
                                     boolean reverseLimitEnabled, double reverseLimit){
        ForwardSoftLimitEnable = forwardLimitEnabled;
        ForwardSoftLimitThreshold = unit.of(forwardLimit).in(Rotations);
        ReverseSoftLimitEnable = reverseLimitEnabled;
        ReverseSoftLimitThreshold = unit.of(reverseLimit).in(Rotations);
    }

    /**
     * Enables or Disables Forward Limit.
     * @param disable Whether to disable or not
     */
    public void disableForwardLimit(boolean disable){
        ForwardSoftLimitEnable = disable ? false : true;
    }

    /**
     * Enables or Disables Reverse Limit.
     * @param disable Whether to disable or not
     */
    public void disableReverseLimit(boolean disable){
        ReverseSoftLimitEnable = disable ? false : true;
    }

    /**
     * Enables or Disables Forward and Reverse Limits.
     * @param disable Whether to disable or not
     */
    public void disableLimits(boolean disable){
        disableForwardLimit(disable);
        disableReverseLimit(disable);
    }

}