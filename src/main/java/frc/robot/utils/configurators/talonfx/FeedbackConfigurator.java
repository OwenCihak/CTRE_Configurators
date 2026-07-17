// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import com.ctre.phoenix6.configs.FeedbackConfigs;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;

/** Automatic assigner for FeedbackConfigs */
public class FeedbackConfigurator extends FeedbackConfigs {

    public class FeedbackDefaultValues{
        public static final double rotorToSensorRatio = 1;
        public static final double sensorToMechanismRatio = 1;

        public static final FeedbackSensorSourceValue sensorSource = FeedbackSensorSourceValue.RotorSensor;

        public static final int id = 0;
    }

    /**
     * Configurator for Phoneix 6 FeedbackConfigs. All values are set to default. Assumes a 1:1 gear ratio between rotor and mechanism.
     */
    public FeedbackConfigurator(){
        this(FeedbackDefaultValues.sensorToMechanismRatio);
    }

    /**
     * Configurator for Phoneix 6 FeedbackConfigs. Use for rotor position.
     * @param sensorToMechanismRatio Gear Ratio between Rotor and Mechanism.
     */
    public FeedbackConfigurator(double sensorToMechanismRatio){
        this(FeedbackDefaultValues.rotorToSensorRatio, sensorToMechanismRatio, FeedbackDefaultValues.sensorSource, FeedbackDefaultValues.id);
    }

    /**
     * Configurator for Phoneix 6 FeedbackConfigs. Use for a remote sensor position.
     * @param rotorToSensorRatio Gear Ratio between Position Sensor and Motor Rotor
     * @param sensorToMechanismRatio Gear Ratio between Position Sensor and Mechanism
     * @param sensorSource Feedback Sensor Source Value
     * @param id CAN ID of Remote Sensor
     */
    public FeedbackConfigurator(double rotorToSensorRatio, double sensorToMechanismRatio, 
                                FeedbackSensorSourceValue sensorSource, int id){
        RotorToSensorRatio = rotorToSensorRatio;
        SensorToMechanismRatio = sensorToMechanismRatio;
        FeedbackSensorSource = sensorSource;
        FeedbackRemoteSensorID = id;
    }

}