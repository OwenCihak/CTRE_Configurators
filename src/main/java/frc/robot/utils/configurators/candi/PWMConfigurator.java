// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.candi;

import static edu.wpi.first.units.Units.Rotations;

import com.ctre.phoenix6.configs.PWM1Configs;
import com.ctre.phoenix6.configs.PWM2Configs;

import edu.wpi.first.units.AngleUnit;
import edu.wpi.first.units.measure.Angle;

/** Add your docs here. */
public class PWMConfigurator {

    public class PWMDefaultValues{
        public static final boolean direction = false;

        public static final double discontinuityPoint = 0.5;
        public static final double offset = 0;

        public static final AngleUnit unit = Rotations;
    }

    private final double discontinuityPoint;
    private final double offset;
    private final boolean direction;

    public PWMConfigurator(){
        this(PWMDefaultValues.discontinuityPoint, PWMDefaultValues.offset);
    }

    public PWMConfigurator(double discontinuityPoint, double offset){
        this(discontinuityPoint, offset, PWMDefaultValues.direction);
    }

    public PWMConfigurator(double discontinuityPoint, double offset, boolean direction){
        this(PWMDefaultValues.unit, discontinuityPoint, offset, direction);
    }

    public PWMConfigurator(AngleUnit unit, double discontinuityPoint, double offset){
        this(unit, discontinuityPoint, offset, PWMDefaultValues.direction);
    }

    public PWMConfigurator(AngleUnit unit, double discontinuityPoint, double offset, boolean direction){
        this.discontinuityPoint = unit.of(discontinuityPoint).in(Rotations);
        this.offset = unit.of(offset).in(Rotations);
        this.direction = direction;
    }

    public PWM1Configs toPWM1(){
        PWM1Configs configs = new PWM1Configs();

        configs.AbsoluteSensorDiscontinuityPoint = discontinuityPoint;
        configs.AbsoluteSensorOffset = offset;
        configs.SensorDirection = direction;

        return configs;
    }

    public PWM2Configs toPWM2(){
        PWM2Configs configs = new PWM2Configs();

        configs.AbsoluteSensorDiscontinuityPoint = discontinuityPoint;
        configs.AbsoluteSensorOffset = offset;
        configs.SensorDirection = direction;

        return configs;
    }

    public Angle getDiscontinuityPoint(AngleUnit unit){
        return unit.of(discontinuityPoint);
    }

    public Angle getDiscontinuityPoint(){
        return Rotations.of(discontinuityPoint);
    }

    public Angle getOffset(AngleUnit unit){
        return unit.of(offset);
    }

    public Angle getOffset(){
        return Rotations.of(offset);
    }

    public boolean getDirection(){
        return direction;
    }

}