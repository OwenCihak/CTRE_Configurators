// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import static edu.wpi.first.units.Units.Amps;

import com.ctre.phoenix6.configs.TorqueCurrentConfigs;

import edu.wpi.first.units.CurrentUnit;

/** Add your docs here. */
public class TorgueCurrentConfigurator extends TorqueCurrentConfigs{

    public class TorgueCurrentDefaultValues{
        public static final double peakForwardCurrent = 800;
        public static final double peakReverseCurrent = -800;
        public static final double neutralDeadband = 0;

        public static final CurrentUnit unit = Amps;
    }

    public TorgueCurrentConfigurator(){
        this(TorgueCurrentDefaultValues.peakForwardCurrent, TorgueCurrentDefaultValues.peakReverseCurrent);
    }

    public TorgueCurrentConfigurator(double peakForwardCurrent, double peakReverseCurrent){
        this(peakForwardCurrent, peakReverseCurrent, TorgueCurrentDefaultValues.neutralDeadband);
    }

    public TorgueCurrentConfigurator(double peakForwardCurrent, double peakReverseCurrent, double neutralDeadband){
        this(TorgueCurrentDefaultValues.unit, peakForwardCurrent, peakReverseCurrent, neutralDeadband);
    }

    public TorgueCurrentConfigurator(CurrentUnit unit, double peakForwardCurrent, double peakReverseCurrent, double neutralDeadband){
        PeakForwardTorqueCurrent = unit.of(peakForwardCurrent).in(Amps);
        PeakReverseTorqueCurrent = unit.of(peakReverseCurrent).in(Amps);
        TorqueNeutralDeadband = unit.of(neutralDeadband).in(Amps);
    }

}
