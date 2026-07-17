// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfxs;

import com.ctre.phoenix6.configs.CommutationConfigs;
import com.ctre.phoenix6.signals.AdvancedHallSupportValue;
import com.ctre.phoenix6.signals.BrushedMotorWiringValue;
import com.ctre.phoenix6.signals.MotorArrangementValue;

/** Add your docs here. */
public class CommutationConfigurator extends CommutationConfigs{

    public class CommutationDefaultValues{
        public static final MotorArrangementValue motorType = MotorArrangementValue.Disabled;
        public static final BrushedMotorWiringValue brushedWiring = BrushedMotorWiringValue.Leads_A_and_B;
        public static final AdvancedHallSupportValue advancedHall = AdvancedHallSupportValue.Disabled;
    }    

    public CommutationConfigurator(){
        this(CommutationDefaultValues.motorType);
    }

    public CommutationConfigurator(MotorArrangementValue motorType){
        this(motorType, CommutationDefaultValues.advancedHall);
    }

    public CommutationConfigurator(MotorArrangementValue motorType, AdvancedHallSupportValue advancedHall){
        this(motorType, CommutationDefaultValues.brushedWiring, advancedHall);
    }
  

    public CommutationConfigurator(BrushedMotorWiringValue brushedWiring, AdvancedHallSupportValue advancedHall){
        this(MotorArrangementValue.Brushed_DC, brushedWiring, advancedHall);
    }

    public CommutationConfigurator(MotorArrangementValue motorType, BrushedMotorWiringValue brushedWiring, AdvancedHallSupportValue advancedHall){
        MotorArrangement = motorType;
        BrushedMotorWiring = brushedWiring;
        AdvancedHallSupport = advancedHall;
    }

}
