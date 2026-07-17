// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.canrange;

import static edu.wpi.first.units.Units.Degrees;

import com.ctre.phoenix6.configs.FovParamsConfigs;

import edu.wpi.first.units.AngleUnit;

/** Add your docs here. */
public class FovConfigurator extends FovParamsConfigs{

    public class FoVDefaultValues{
        public static final double centerX = 0;
        public static final double centerY = 0;
        public static final double rangeX = 27;
        public static final double rangeY = 27;
    }

    public FovConfigurator(){
        this(FoVDefaultValues.centerX, FoVDefaultValues.centerY, FoVDefaultValues.rangeX, FoVDefaultValues.rangeY);
    }

    public FovConfigurator(double centerX, double centerY, double rangeX, double rangeY){
        this(Degrees, centerX, centerY, rangeX, rangeY);
    }

    public FovConfigurator(AngleUnit unit, double centerX, double centerY, double rangeX, double rangeY){
        FOVCenterX = unit.of(centerX).in(Degrees);
        FOVCenterY = unit.of(centerY).in(Degrees);
        FOVRangeX = unit.of(rangeX).in(Degrees);
        FOVRangeY = unit.of(rangeY).in(Degrees);
    }

}
