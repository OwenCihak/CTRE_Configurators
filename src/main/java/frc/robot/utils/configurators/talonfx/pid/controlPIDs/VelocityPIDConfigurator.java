// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx.pid.controlPIDs;

import static edu.wpi.first.units.Units.Degrees;

import com.ctre.phoenix6.signals.GainSchedBehaviorValue;
import com.ctre.phoenix6.signals.GravityTypeValue;

import frc.robot.utils.configurators.talonfx.pid.PIDConfigurator;

/** Automatic assigner for Velocity PID Configs. */
public class VelocityPIDConfigurator extends PIDConfigurator{

    /**
     * PID Configurator for Velocity Controls. GainBehavior is set to Inactive.
     * @param S Static Feedforward
     * @param V Velocity Feedforward
     * @param P Proportional Gain
     * @param D Derivative Gain
     * @param I Integral Gain
     */
    public VelocityPIDConfigurator(double S, double V, double P, double D, double I){
        this(S, V, P, D, I, GainSchedBehaviorValue.Inactive);
    }

    /**
     * PID Configurator for Velocity Controls.
     * @param S Static Feedforward
     * @param V Velocity Feedforward
     * @param P Proportional Gain
     * @param D Derivative Gain
     * @param I Integral Gain
     * @param gainBehavior GainSchedBehavior Value
     */
    public VelocityPIDConfigurator(double S, double V, double P, double D, double I, GainSchedBehaviorValue gainBehavior){
        super(0, S, V, 0, P, D, I, GravityTypeValue.Elevator_Static, Degrees, 0, gainBehavior);
    }

}
