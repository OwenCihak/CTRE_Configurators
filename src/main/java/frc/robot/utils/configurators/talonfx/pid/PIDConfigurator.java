// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx.pid;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.Slot1Configs;
import com.ctre.phoenix6.configs.Slot2Configs;
import com.ctre.phoenix6.signals.GainSchedBehaviorValue;
import com.ctre.phoenix6.signals.GravityTypeValue;

import edu.wpi.first.units.AngleUnit;
import edu.wpi.first.units.measure.Angle;

/** Automatic assigner for Slot PID Configs */
public class PIDConfigurator {

    private final double P;
    private final double I;
    private final double D;
    private final double V;
    private final double S;
    private final double G;
    private final double A;
    private final GravityTypeValue gravityType;
    private final Angle gravityOffset;
    private final GainSchedBehaviorValue gainBehavior;

    /**
     * Configurator for Phoenix 6 SlotConfigs.
     * @param G
     * @param S
     * @param V
     * @param A
     * @param P
     * @param D
     * @param I
     * @param gravityType
     * @param offsetUnit
     * @param gravityOffset
     */
    public PIDConfigurator(double G, double S, double V, double A, 
                           double P, double D, double I, 
                           GravityTypeValue gravityType, AngleUnit offsetUnit, double gravityOffset){
        this(G, S, V, A, P, D, I, gravityType, offsetUnit, gravityOffset, GainSchedBehaviorValue.Inactive);
    }

    public PIDConfigurator(double G, double S, double V, double A, 
                           double P, double D, double I, 
                           GravityTypeValue gravityType, AngleUnit offsetUnit, double gravityOffset, GainSchedBehaviorValue gainBehavior){
        this.P = P;
        this.I = I;
        this.D = D;
        this.V = V;
        this.S = S;
        this.G = G;
        this.A = A;
        this.gravityType = gravityType;
        this.gravityOffset = offsetUnit.of(gravityOffset);
        this.gainBehavior = gainBehavior;
    }

    /**
     * Assigns PID values to Slot0
     * @return Slot0Configs
     */
    public Slot0Configs toSlot0(){
        Slot0Configs configs = new Slot0Configs();

        configs.withKP(P);
        configs.withKI(I);
        configs.withKD(D);
        configs.withKV(V);
        configs.withKS(S);
        configs.withKG(G);
        configs.withKA(A);
        configs.withGravityType(gravityType);
        configs.withGravityArmPositionOffset(gravityOffset);
        configs.withGainSchedBehavior(gainBehavior);

        return configs;
    }

    /**
     * Assigns PID values to Slot1
     * @return Slot1Configs
     */
    public Slot1Configs toSlot1(){
        Slot1Configs configs = new Slot1Configs();
        
        configs.withKP(P);
        configs.withKI(I);
        configs.withKD(D);
        configs.withKV(V);
        configs.withKS(S);
        configs.withKG(G);
        configs.withKA(A);
        configs.withGravityType(gravityType);
        configs.withGravityArmPositionOffset(gravityOffset);
        configs.withGainSchedBehavior(gainBehavior);

        return configs;
    }

    /**
     * Assigns PID values to Slot2
     * @return Slot2Configs
     */
    public Slot2Configs toSlot2(){
        Slot2Configs configs = new Slot2Configs();
        
        configs.withKP(P);
        configs.withKI(I);
        configs.withKD(D);
        configs.withKV(V);
        configs.withKS(S);
        configs.withKG(G);
        configs.withKA(A);
        configs.withGravityType(gravityType);
        configs.withGravityArmPositionOffset(gravityOffset);
        configs.withGainSchedBehavior(gainBehavior);
        
        return configs;
    }

    /**
     * Gets the P (Proportional Gain) value
     * @return P
     */
    public double getP(){
        return P;
    }

    /**
     * Gets the I (Integral Gain) value
     * @return I
     */
    public double getI(){
        return I;
    }

    /**
     * Gets the D (Derivative Gain) value
     * @return D
     */
    public double getD(){
        return D;
    }

    /**
     * Gets the V (Velocity Feedforward) value
     * @return V
     */
    public double getV(){
        return V;
    }

    /**
     * Gets the S (Static Feedforward) value
     * @return S
     */    
    public double getS(){
        return S;
    }

    /**
     * Gets the G (Gravity Feedforward) value
     * @return G
     */    
    public double getG(){
        return G;
    }

    /**
     * Gets the A (Acceleration Feedforward) value
     * @return A
     */
    public double getA(){
        return A;
    }

    /**
     * Gets the GravityType
     * @return GravityType
     */
    public GravityTypeValue getGravityType(){
        return gravityType;
    }

    /**
     * Gets the GravityOffset in Degrees
     * @return GravityOffset
     */
    public Angle getGravityOffset(){
        return gravityOffset;
    }

    /**
     * Gets the GainSchedBehavior
     * @return GainBehavior
     */
    public GainSchedBehaviorValue getGainBehavior(){
        return gainBehavior;
    }

}
