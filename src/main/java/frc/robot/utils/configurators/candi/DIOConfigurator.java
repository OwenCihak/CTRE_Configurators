// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.candi;

import com.ctre.phoenix6.configs.DigitalInputsConfigs;
import com.ctre.phoenix6.signals.S1CloseStateValue;
import com.ctre.phoenix6.signals.S1FloatStateValue;
import com.ctre.phoenix6.signals.S2CloseStateValue;
import com.ctre.phoenix6.signals.S2FloatStateValue;

/** Add your docs here. */
public class DIOConfigurator extends DigitalInputsConfigs{

    public class DIODefaultValues{
        public static final S1FloatStateValue s1Float = S1FloatStateValue.FloatDetect;
        public static final S2FloatStateValue s2Float = S2FloatStateValue.FloatDetect;

        public static final S1CloseStateValue s1Close = S1CloseStateValue.CloseWhenFloating;
        public static final S2CloseStateValue s2Close = S2CloseStateValue.CloseWhenFloating;
    }

    public DIOConfigurator(){
        this(DIODefaultValues.s1Float, DIODefaultValues.s1Close);
    }

    public DIOConfigurator(S1FloatStateValue s1Float, S1CloseStateValue s1Close){
        this(s1Float, DIODefaultValues.s2Float, s1Close, DIODefaultValues.s2Close);
    }

    public DIOConfigurator(S2FloatStateValue s2Float, S2CloseStateValue s2Close){
        this(DIODefaultValues.s1Float, s2Float, DIODefaultValues.s1Close, s2Close);
    }

    public DIOConfigurator(S1FloatStateValue s1Float, S2FloatStateValue s2Float, 
                           S1CloseStateValue s1Close, S2CloseStateValue s2Close){
        S1FloatState = s1Float;
        S2FloatState = s2Float;
        S1CloseState = s1Close;
        S2CloseState = s2Close;
    }

}
