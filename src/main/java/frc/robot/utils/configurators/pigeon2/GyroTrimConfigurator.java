// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.pigeon2;

import com.ctre.phoenix6.configs.GyroTrimConfigs;

/** Add your docs here. */
public class GyroTrimConfigurator extends GyroTrimConfigs{

    public class GyroTrimDefaultValues{
        public static final double xScalar = 0;
        public static final double yScalar = 0;
        public static final double zScalar = 0;
    }

    public GyroTrimConfigurator(){
        this(GyroTrimDefaultValues.xScalar, GyroTrimDefaultValues.yScalar);
    }

    public GyroTrimConfigurator(double xScalar, double yScalar){
        this(xScalar, yScalar, GyroTrimDefaultValues.zScalar);
    }

    public GyroTrimConfigurator(double xScalar, double yScalar, double zScalar){
        GyroScalarX = xScalar;
        GyroScalarY = yScalar;
        GyroScalarZ = zScalar;
    }

}