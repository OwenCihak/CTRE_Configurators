// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators;

import com.ctre.phoenix6.configs.CustomParamsConfigs;

/** Add your docs here. */
public class CustomParamConfigurator extends CustomParamsConfigs{

    public class CustomParamDefaultValues{
        public static final int param0 = 0;
        public static final int param1 = 0;
    }

    public CustomParamConfigurator(){
        this(CustomParamDefaultValues.param0, CustomParamDefaultValues.param1);
    }

    public CustomParamConfigurator(int param0, int param1){
        CustomParam0 = param0;
        CustomParam1 = param1;
    }

}
