// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import static edu.wpi.first.units.Units.Rotations;
import static edu.wpi.first.units.Units.RotationsPerSecond;
import static edu.wpi.first.units.Units.RotationsPerSecondPerSecond;
import static edu.wpi.first.units.Units.Second;
import static edu.wpi.first.units.Units.Seconds;

import com.ctre.phoenix6.configs.MotionMagicConfigs;

import edu.wpi.first.units.AngleUnit;
import edu.wpi.first.units.TimeUnit;

/** Add your docs here. */
public class MotionMagicConfigurator extends MotionMagicConfigs{

    public class MotionMagicDefaultValues{
        public static final double velocity = 0;
        public static final double acceleration = 0;
        public static final double jerk = 0;

        public static final AngleUnit measureUnit = Rotations;
        public static final TimeUnit timeUnit = Seconds;
    }

    /**
     * Configurator for Phoenix 6 MotionMagicConfigs. All values are set to 0.
     */
    public MotionMagicConfigurator(){
        this(MotionMagicDefaultValues.velocity, MotionMagicDefaultValues.acceleration);
    }

    /**
     * Configurator for Phoneix 6 MotionMagicConfigs. Velocity is measured in RotationsPerSecond. Jerk is not used.
     * @param velocity
     * @param acceleration
     */
    public MotionMagicConfigurator(double velocity, double acceleration){
        this(velocity, acceleration, MotionMagicDefaultValues.jerk);
    }

    /**
     * Configurator for Phoneix 6 MotionMagicConfigs. Velocity is measured in RotationsPerSecond.
     * @param velocity Maximum Velocity
     * @param acceleration Target Acceleration
     * @param jerk Target Jerk
     */
    public MotionMagicConfigurator(double velocity, double acceleration, double jerk){
        this(MotionMagicDefaultValues.measureUnit, MotionMagicDefaultValues.timeUnit, velocity, acceleration, jerk);
    }

    /**
     * Configurator for Phoneix 6 MotionMagicConfigs. Assumes common TimeUnit among all variables (e.g. Rotations/Second/Second or Degrees/Minute/Minute/Minute)
     * @param measureUnit Value Angular Velocity is measured in
     * @param timeUnit Time Reference for Velocity, Acceleration, and Jerk.
     * @param velocity Maximum Velocity
     * @param acceleration Target Acceleration
     * @param jerk Target Jerk
     */
    public MotionMagicConfigurator(AngleUnit measureUnit, TimeUnit timeUnit, double velocity, double acceleration, double jerk){
        MotionMagicCruiseVelocity = measureUnit.per(timeUnit).of(velocity).in(RotationsPerSecond);
        MotionMagicAcceleration = measureUnit.per(timeUnit).per(timeUnit).of(acceleration).in(RotationsPerSecondPerSecond);
        MotionMagicJerk = measureUnit.per(timeUnit).per(timeUnit).per(timeUnit).of(jerk).in(RotationsPerSecondPerSecond.per(Second));
    }

}