// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import static edu.wpi.first.units.Units.Seconds;

import com.ctre.phoenix6.configs.ClosedLoopRampsConfigs;
import com.ctre.phoenix6.configs.OpenLoopRampsConfigs;

import edu.wpi.first.units.TimeUnit;

/** Add your docs here. */
public class RampConfigurator {

    public class RampDefaultValues{
        public static final double dutyCycle = 0;
        public static final double voltage = 0;
        public static final double torque = 0;

        public static final TimeUnit unit = Seconds;
    }

    private final double dutyCycle;
    private final double voltage;
    private final double torque;
    private final TimeUnit unit;

    public RampConfigurator(){
        this(RampDefaultValues.voltage);
    }

    public RampConfigurator(double voltage){
        this(RampDefaultValues.dutyCycle, voltage);
    }

    public RampConfigurator(double dutyCycle, double voltage){
        this(dutyCycle, voltage, RampDefaultValues.torque);
    }

    public RampConfigurator(double dutyCycle, double voltage, double torque){
        this(RampDefaultValues.unit, dutyCycle, voltage, torque);
    }

    public RampConfigurator(TimeUnit unit, double dutyCycle, double voltage, double torque){
        this.unit = unit;
        this.dutyCycle = dutyCycle;
        this.voltage = voltage;
        this.torque = torque;
    }

    public ClosedLoopRampsConfigs toClosedLoop(){
        ClosedLoopRampsConfigs configs = new ClosedLoopRampsConfigs();

        configs.DutyCycleClosedLoopRampPeriod = unit.of(dutyCycle).in(Seconds);
        configs.VoltageClosedLoopRampPeriod = unit.of(voltage).in(Seconds);
        configs.TorqueClosedLoopRampPeriod = unit.of(torque).in(Seconds);

        return configs;
    }

    public OpenLoopRampsConfigs toOpenLoop(){
        OpenLoopRampsConfigs configs = new OpenLoopRampsConfigs();

        configs.DutyCycleOpenLoopRampPeriod = unit.of(dutyCycle).in(Seconds);
        configs.VoltageOpenLoopRampPeriod = unit.of(voltage).in(Seconds);
        configs.TorqueOpenLoopRampPeriod = unit.of(torque).in(Seconds);

        return configs;
    }

}