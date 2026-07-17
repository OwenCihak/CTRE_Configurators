// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.candle;

import com.ctre.phoenix6.configs.CANdleFeaturesConfigs;
import com.ctre.phoenix6.signals.Enable5VRailValue;
import com.ctre.phoenix6.signals.StatusLedWhenActiveValue;
import com.ctre.phoenix6.signals.VBatOutputModeValue;

/** Add your docs here. */
public class CANdleFeaturesConfigurator extends CANdleFeaturesConfigs{

    public class CANdleFeaturesDefaultValues{
        public static final Enable5VRailValue vRail = Enable5VRailValue.Enabled;
        public static final StatusLedWhenActiveValue led = StatusLedWhenActiveValue.Enabled;
        public static final VBatOutputModeValue vBat = VBatOutputModeValue.On;
    }

    public CANdleFeaturesConfigurator(){
        this(CANdleFeaturesDefaultValues.vRail);
    }

    public CANdleFeaturesConfigurator(Enable5VRailValue vRail){
        this(vRail, CANdleFeaturesDefaultValues.led);
    }

    public CANdleFeaturesConfigurator(StatusLedWhenActiveValue led){
        this(CANdleFeaturesDefaultValues.vRail, led);
    }

    public CANdleFeaturesConfigurator(VBatOutputModeValue vBat){
        this(CANdleFeaturesDefaultValues.vRail, vBat);
    }

    public CANdleFeaturesConfigurator(StatusLedWhenActiveValue led, VBatOutputModeValue vBat){
        this(CANdleFeaturesDefaultValues.vRail, led, vBat);
    }

    public CANdleFeaturesConfigurator(Enable5VRailValue vRail, VBatOutputModeValue vBat){
        this(vRail, CANdleFeaturesDefaultValues.led, vBat);
    }

    public CANdleFeaturesConfigurator(Enable5VRailValue vRail, StatusLedWhenActiveValue led){
        this(vRail, led, CANdleFeaturesDefaultValues.vBat);
    }

    public CANdleFeaturesConfigurator(Enable5VRailValue vRail, StatusLedWhenActiveValue led, VBatOutputModeValue vBat){
        Enable5VRail = vRail;
        StatusLedWhenActive = led;
        VBatOutputMode = vBat;
    }

}
