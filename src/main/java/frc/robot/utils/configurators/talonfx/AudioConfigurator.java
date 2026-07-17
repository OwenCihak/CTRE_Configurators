// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import com.ctre.phoenix6.configs.AudioConfigs;

/** Automatic assigner for AudioConfigs */
public class AudioConfigurator extends AudioConfigs{

    public class AudioDefaultValues{
        public static final boolean beepOnBoot = true;
        public static final boolean beepOnConfig = true;
        public static final boolean allowMusicWhileDisabled = false;
    }

    /**
     * Configurator for Phoenix 6 AudioConfigs. All values are set to default.
     */
    public AudioConfigurator(){
        this(AudioDefaultValues.beepOnBoot, AudioDefaultValues.beepOnConfig);
    }

    /**
     * Configurator for Phoenix 6 AudioConfigs. Does not allow music to be played while disabled.
     * @param beepOnBoot Whether to have the motor when it boots up or not
     * @param beepOnConfig Whether to have the motor when it configures or not
     */
    public AudioConfigurator(boolean beepOnBoot, boolean beepOnConfig){
        this(beepOnBoot, beepOnConfig, AudioDefaultValues.allowMusicWhileDisabled);
    }

    /**
     * Configurator for Phoenix 6 AudioConfigs. Sets BeepOnBoot and BeepOnConfig to true.
     * @param allowMusicWhileDisabled
     */
    public AudioConfigurator(boolean allowMusicWhileDisabled){
        this(AudioDefaultValues.beepOnBoot, AudioDefaultValues.beepOnConfig, allowMusicWhileDisabled);
    }

    /**
     * Configurator for Phoenix 6 AudioConfigs.
     * @param beepOnBoot Whether to have the motor when it boots up or not
     * @param beepOnConfig Whether to have the motor when it configures or not
     * @param allowMusicWhileDisabled Whether to allow music to be played while robot is disabled or not
     */
    public AudioConfigurator(boolean beepOnBoot, boolean beepOnConfig, boolean allowMusicWhileDisabled){
        BeepOnBoot = beepOnBoot;
        BeepOnConfig = beepOnConfig;
        AllowMusicDurDisable = allowMusicWhileDisabled;
    }

    public void disableBeepOnBoot(boolean disable){
        BeepOnBoot = disable ? false : true;
    }

    public void disableBeepOnConfig(boolean disable){
        BeepOnConfig = disable ? false : true;
    }

    public void disableBeeps(boolean disable){
        disableBeepOnBoot(disable);
        disableBeepOnConfig(disable);
    }

    public void disableMusicWhileDisables(boolean disable){
        AllowMusicDurDisable = disable ? false : true;
    }

}