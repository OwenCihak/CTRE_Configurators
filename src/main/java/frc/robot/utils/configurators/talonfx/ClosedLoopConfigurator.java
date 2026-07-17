// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import static edu.wpi.first.units.Units.Rotations;

import com.ctre.phoenix6.configs.ClosedLoopGeneralConfigs;
import com.ctre.phoenix6.signals.GainSchedKpBehaviorValue;

import edu.wpi.first.units.AngleUnit;

/** Add your docs here. */
public class ClosedLoopConfigurator extends ClosedLoopGeneralConfigs{

    public class ClosedLoopDefaultValues{
        public static final boolean continuousWrap = false;
        public static final boolean differentialWrap = false;

        public static final double gainThreshold = 0.0;

        public static final GainSchedKpBehaviorValue gainBehavior = GainSchedKpBehaviorValue.Continuous;

        public static final AngleUnit unit = Rotations;
    }

    public ClosedLoopConfigurator(){
        this(ClosedLoopDefaultValues.continuousWrap);
    }

    public ClosedLoopConfigurator(boolean continuousWrap){
        this(continuousWrap, ClosedLoopDefaultValues.differentialWrap);
    }

    public ClosedLoopConfigurator(boolean continuousWrap, boolean differentialWrap){
        this(continuousWrap, differentialWrap, ClosedLoopDefaultValues.gainThreshold);
    }

    public ClosedLoopConfigurator(boolean continuousWrap, boolean differentialWrap, double gainThreshold){
        this(continuousWrap, differentialWrap, gainThreshold, ClosedLoopDefaultValues.gainBehavior);
    }

    public ClosedLoopConfigurator(boolean continuousWrap, boolean differentialWrap, 
                                  double gainThreshold, GainSchedKpBehaviorValue gainBehavior){
        this(continuousWrap, differentialWrap, ClosedLoopDefaultValues.unit, gainThreshold, gainBehavior);
    }

    public ClosedLoopConfigurator(boolean continuousWrap, boolean differentialWrap, 
                                  AngleUnit unit, double gainThreshold, GainSchedKpBehaviorValue gainBehavior){
        ContinuousWrap = continuousWrap;
        DifferentialContinuousWrap = differentialWrap;
        GainSchedErrorThreshold = unit.of(gainThreshold).in(Rotations);
        GainSchedKpBehavior = gainBehavior;
    }

}