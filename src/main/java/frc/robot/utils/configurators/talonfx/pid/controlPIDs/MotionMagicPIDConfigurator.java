// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx.pid.controlPIDs;

import static edu.wpi.first.units.Units.Degrees;

import com.ctre.phoenix6.signals.GainSchedBehaviorValue;
import com.ctre.phoenix6.signals.GravityTypeValue;

import edu.wpi.first.units.AngleUnit;
import frc.robot.utils.configurators.talonfx.pid.PIDConfigurator;

/** Automatic assigner for MotionMagic PID Configs. */
public class MotionMagicPIDConfigurator extends PIDConfigurator{

    /**
     * PID Configurator for MotionMagic Controls. GainBehavior is set to Inactive and GravityOffset is set to 0 degrees.
     * @param G Gravity Feedforward
     * @param S Static Feedforward
     * @param V Velocity Feedforward
     * @param A Acceleration Feedforward
     * @param P Proportional Gain
     * @param D Derivative Gain
     * @param I Integral Gain
     * @param gravityType GravityType Value
     */
    public MotionMagicPIDConfigurator(double G, double S, double V, double A, 
                                      double P, double D, double I, 
                                      GravityTypeValue gravityType){
        this(G, S, V, A, P, D, I, gravityType, Degrees, 0);
    }

    /**
     * PID Configurator for MotionMagic Controls. GainBehavior is set to Inactive.
     * @param G Gravity Feedforward
     * @param S Static Feedforward
     * @param V Velocity Feedforward
     * @param A Acceleration Feedforward
     * @param P Proportional Gain
     * @param D Derivative Gain
     * @param I Integral Gain
     * @param gravityType GravityType Value
     * @param gravityOffset Gravity Offset
     */
    public MotionMagicPIDConfigurator(double G, double S, double V, double A, 
                                      double P, double D, double I, 
                                      GravityTypeValue gravityType, AngleUnit offsetUnit, double gravityOffset){
        super(G, S, V, A, P, D, I, gravityType, offsetUnit, gravityOffset);
    }


    /**
     * PID Configurator for MotionMagic Controls. GravityOffset is set to 0 degrees.
     * @param G Gravity Feedforward
     * @param S Static Feedforward
     * @param V Velocity Feedforward
     * @param A Acceleration Feedforward
     * @param P Proportional Gain
     * @param D Derivative Gain
     * @param I Integral Gain
     * @param gravityType GravityType Value
     * @param gravityOffset Gravity Offset
     * @param gainBehavior GainSchedBehavior Value
     */
    public MotionMagicPIDConfigurator(double G, double S, double V, double A, 
                                      double P, double D, double I, 
                                      GravityTypeValue gravityType, GainSchedBehaviorValue gainBehavior){
        super(G, S, V, A, P, D, I, gravityType, Degrees, 0, gainBehavior);
    }

    /**
     * PID Configurator for MotionMagic Controls.
     * @param G Gravity Feedforward
     * @param S Static Feedforward
     * @param V Velocity Feedforward
     * @param A Acceleration Feedforward
     * @param P Proportional Gain
     * @param D Derivative Gain
     * @param I Integral Gain
     * @param gravityType GravityType Value
     * @param gravityOffset Gravity Offset
     * @param gainBehavior GainSchedBehavior Value
     */
    public MotionMagicPIDConfigurator(double G, double S, double V, double A, 
                                      double P, double D, double I, 
                                      GravityTypeValue gravityType, AngleUnit offsetUnit, double gravityOffset, 
                                      GainSchedBehaviorValue gainBehavior){
        super(G, S, V, A, P, D, I, gravityType, offsetUnit, gravityOffset, gainBehavior);
    }

}
