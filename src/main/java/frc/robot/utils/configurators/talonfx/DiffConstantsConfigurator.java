// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Volts;

import com.ctre.phoenix6.configs.DifferentialConstantsConfigs;

import edu.wpi.first.units.CurrentUnit;
import edu.wpi.first.units.VoltageUnit;

/** Add your docs here. */
public class DiffConstantsConfigurator extends DifferentialConstantsConfigs{
    
    public class DiffConstantsDefaultValues{
        public static final double dutyCyle = 1;
        public static final double voltage = 16;
        public static final double torqueCurrent = 800;

        public static final VoltageUnit voltageUnit = Volts;
        public static final CurrentUnit currentUnit = Amps;
    }

    public DiffConstantsConfigurator(){
        this(DiffConstantsDefaultValues.voltage);
        
    }

    public DiffConstantsConfigurator(double voltage){
        this(DiffConstantsDefaultValues.dutyCyle, voltage);
    }

    public DiffConstantsConfigurator(double dutyCyle, double voltage){
        this(dutyCyle, voltage, DiffConstantsDefaultValues.torqueCurrent);
    }

    public DiffConstantsConfigurator(double dutyCycle, double voltage, double torqueCurrent){
        this(dutyCycle, DiffConstantsDefaultValues.voltageUnit, voltage, torqueCurrent);
    }

    public DiffConstantsConfigurator(double dutyCycle, 
                                             double voltage, 
                                             CurrentUnit currentUnit, double torqueCurrent){
        this(dutyCycle, DiffConstantsDefaultValues.voltageUnit, voltage, currentUnit, torqueCurrent);
    }

    public DiffConstantsConfigurator(double dutyCycle, 
                                             VoltageUnit voltageUnit, double voltage, 
                                             double torqueCurrent){
        this(dutyCycle, voltageUnit, voltage, DiffConstantsDefaultValues.currentUnit, torqueCurrent);
    }

    public DiffConstantsConfigurator(double dutyCycle, 
                                             VoltageUnit voltageUnit, double voltage, 
                                             CurrentUnit currentUnit, double torqueCurrent){
        PeakDifferentialDutyCycle = dutyCycle;
        PeakDifferentialVoltage = voltageUnit.of(voltage).in(Volts);
        PeakDifferentialTorqueCurrent = currentUnit.of(torqueCurrent).in(Amps);
    }

}
