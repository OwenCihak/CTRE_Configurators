// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx.pid.controlPIDs;

import static edu.wpi.first.units.Units.Degrees;

import com.ctre.phoenix6.signals.GainSchedBehaviorValue;
import com.ctre.phoenix6.signals.GravityTypeValue;

import edu.wpi.first.units.AngleUnit;
import frc.robot.utils.configurators.talonfx.pid.PIDConfigurator;

/** Automatic assigner for Position PID Configs. */
public class PositionPIDConfigurator extends PIDConfigurator{

    /**
     * PID Configurator for Position Controls. GainBehavior is set to Inactive and GravityOffset is set to 0 degrees.
     * @param G Gravity Feedforward
     * @param S Static Feedforward
     * @param P Proportional Gain
     * @param D Derivative Gain
     * @param I Integral Gain
     * @param gravityType GravityType Value
     * @param gravityOffset Gravity Offset in Degrees
     */
    public PositionPIDConfigurator(double G, double S, double P, double D, double I,
                                   GravityTypeValue gravityType){
        this(G, S, P, D, I, gravityType, Degrees, 0);
    }

    /**
     * PID Configurator for Position Controls. GainBehavior is set to Inactive.
     * @param G Gravity Feedforward
     * @param S Static Feedforward
     * @param P Proportional Gain
     * @param D Derivative Gain
     * @param I Integral Gain
     * @param gravityType GravityType Value
     * @param gravityOffset Gravity Offset in Specified Unit
     */
    public PositionPIDConfigurator(double G, double S, double P, double D, double I,
                                   GravityTypeValue gravityType, AngleUnit offsetUnit, double gravityOffset){
        this(G, S, P, D, I, gravityType, offsetUnit, gravityOffset, GainSchedBehaviorValue.Inactive);
    }

    /**
     * PID Configurator for Position Controls. GravityOffset is set to 0 degrees.
     * @param G Gravity Feedforward
     * @param S Static Feedforward
     * @param P Proportional Gain
     * @param D Derivative Gain
     * @param I Integral Gain
     * @param gravityType GravityType Value
     * @param gainBehavior GainSchedBehavior Value
     */
    public PositionPIDConfigurator(double G, double S, double P, double D, double I,
                                   GravityTypeValue gravityType, GainSchedBehaviorValue gainBehavior){
        this(G, S, P, D, I, gravityType, Degrees, 0, gainBehavior);
    }

    /**
     * PID Configurator for Position Controls.
     * @param G Gravity Feedforward
     * @param S Static Feedforward
     * @param P Proportional Gain
     * @param D Derivative Gain
     * @param I Integral Gain
     * @param gravityType GravityType Value
     * @param gravityOffset Gravity Offset in Degrees
     * @param gainBehavior GainSchedBehavior Value
     */
    public PositionPIDConfigurator(double G, double S, double P, double D, double I,
                                   GravityTypeValue gravityType, AngleUnit offsetUnit, double gravityOffset, GainSchedBehaviorValue gainBehavior){
        super(G, S, 0.0, 0.0, P, D, I, gravityType, offsetUnit, gravityOffset, gainBehavior);
    }

}
