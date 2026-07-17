// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.candi;

import com.ctre.phoenix6.configs.QuadratureConfigs;

/** Add your docs here. */
public class QuadratureConfigurator extends QuadratureConfigs{

    public class QuadratureDefaultValues{
        public static final int edges = 4096;

        public static final boolean direction = false;
    }

    public QuadratureConfigurator(){
        this(QuadratureDefaultValues.edges);
    }

    public QuadratureConfigurator(boolean direction){
        this(QuadratureDefaultValues.edges, direction);
    }

    public QuadratureConfigurator(int edges){
        this(edges, QuadratureDefaultValues.direction);
    }

    public QuadratureConfigurator(int edges, boolean direction){
        QuadratureEdgesPerRotation = edges;
        SensorDirection = direction;
    }

}
