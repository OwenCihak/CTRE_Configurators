// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import static edu.wpi.first.units.Units.Rotations;

import com.ctre.phoenix6.configs.HardwareLimitSwitchConfigs;
import com.ctre.phoenix6.signals.ForwardLimitSourceValue;
import com.ctre.phoenix6.signals.ForwardLimitTypeValue;
import com.ctre.phoenix6.signals.ReverseLimitSourceValue;
import com.ctre.phoenix6.signals.ReverseLimitTypeValue;

import edu.wpi.first.units.AngleUnit;

/** Add your docs here. */
public class HardwareLimitConfigurator extends HardwareLimitSwitchConfigs{

    public class HardwareLimitDefaultValues{
        public static final boolean forwardAutosetEnable = false;
        public static final double forwardAutosetPos = 0;
        public static final int forwardID = 0;
        public static final ForwardLimitSourceValue forwardSource = ForwardLimitSourceValue.LimitSwitchPin;
        public static final ForwardLimitTypeValue forwardType = ForwardLimitTypeValue.NormallyOpen;

        public static final boolean reverseAutosetEnable = false;
        public static final double reverseAutosetPos = 0;
        public static final int reverseID = 0;
        public static final ReverseLimitSourceValue reverseSource = ReverseLimitSourceValue.LimitSwitchPin;
        public static final ReverseLimitTypeValue reverseType = ReverseLimitTypeValue.NormallyOpen;

        public static final AngleUnit unit = Rotations;
    }

    public HardwareLimitConfigurator(){
        ForwardLimitAutosetPositionEnable = HardwareLimitDefaultValues.forwardAutosetEnable;
        ReverseLimitAutosetPositionEnable = HardwareLimitDefaultValues.reverseAutosetEnable;
    }

    public HardwareLimitConfigurator(double forwardAutosetPos, int forwardID, 
                                    ForwardLimitSourceValue forwardSource, ForwardLimitTypeValue forwardType){
        this(true, forwardAutosetPos, forwardID, forwardSource, forwardType);
    }

    public HardwareLimitConfigurator(boolean forwardAutosetEnable, double forwardAutosetPos, int forwardID, 
                                    ForwardLimitSourceValue forwardSource, ForwardLimitTypeValue forwardType){
        this(forwardAutosetEnable, forwardAutosetPos, forwardID, forwardSource, forwardType, 
             HardwareLimitDefaultValues.reverseAutosetEnable, HardwareLimitDefaultValues.reverseAutosetPos, 
             HardwareLimitDefaultValues.reverseID, HardwareLimitDefaultValues.reverseSource, HardwareLimitDefaultValues.reverseType);                         
    }

    public HardwareLimitConfigurator(double reverseAutosetPos, int reverseID,
                                    ReverseLimitSourceValue reverseSource, ReverseLimitTypeValue reverseType){
        this(true, reverseAutosetPos, reverseID, reverseSource, reverseType);
    }

    public HardwareLimitConfigurator(boolean reverseAutosetEnable, double reverseAutosetPos, int reverseID,
                                    ReverseLimitSourceValue reverseSource, ReverseLimitTypeValue reverseType){
        this(HardwareLimitDefaultValues.forwardAutosetEnable, HardwareLimitDefaultValues.forwardAutosetPos, 
             HardwareLimitDefaultValues.forwardID, HardwareLimitDefaultValues.forwardSource, HardwareLimitDefaultValues.forwardType, 
             reverseAutosetEnable, reverseAutosetPos, reverseID, reverseSource, reverseType);
    }

    public HardwareLimitConfigurator(boolean forwardAutosetEnable, double forwardAutosetPos, int forwardID, 
                                    ForwardLimitSourceValue forwardSource, ForwardLimitTypeValue forwardType,
                                    boolean reverseAutosetEnable, double reverseAutosetPos, int reverseID,
                                    ReverseLimitSourceValue reverseSource, ReverseLimitTypeValue reverseType){
        this(HardwareLimitDefaultValues.unit, forwardAutosetEnable, forwardAutosetPos, forwardID, forwardSource, forwardType, 
             reverseAutosetEnable, reverseAutosetPos, reverseID, reverseSource, reverseType);
    }

    public HardwareLimitConfigurator(AngleUnit unit, 
                                     boolean forwardAutosetEnable, double forwardAutosetPos, int forwardID, 
                                     ForwardLimitSourceValue forwardSource, ForwardLimitTypeValue forwardType,
                                     boolean reverseAutosetEnable, double reverseAutosetPos, int reverseID,
                                     ReverseLimitSourceValue reverseSource, ReverseLimitTypeValue reverseType){
        ForwardLimitAutosetPositionEnable = forwardAutosetEnable;
        ForwardLimitAutosetPositionValue = unit.of(forwardAutosetPos).in(Rotations);
        ForwardLimitRemoteSensorID = forwardID;
        ForwardLimitSource = forwardSource;
        ForwardLimitType = forwardType;

        ReverseLimitAutosetPositionEnable = reverseAutosetEnable;
        ReverseLimitAutosetPositionValue = unit.of(reverseAutosetPos).in(Rotations);
        ReverseLimitRemoteSensorID = reverseID;
        ReverseLimitSource = reverseSource;
        ReverseLimitType = reverseType;
    }

}
