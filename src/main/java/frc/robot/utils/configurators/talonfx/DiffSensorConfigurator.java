// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import com.ctre.phoenix6.configs.DifferentialSensorsConfigs;
import com.ctre.phoenix6.signals.DifferentialSensorSourceValue;

/** Add your docs here. */
public class DiffSensorConfigurator extends DifferentialSensorsConfigs{

    public class DiffSensorDefaultValues{
        public static final int talonID = 0;
        public static final int remotedID = 0;

        public static final double ratio = 1;

        public static final DifferentialSensorSourceValue source = DifferentialSensorSourceValue.Disabled;
    }

    public DiffSensorConfigurator(){
        DifferentialSensorSource = DiffSensorDefaultValues.source;
    }

    public DiffSensorConfigurator(DifferentialSensorSourceValue source, int talonID, int remoteID){
        this(source, talonID, remoteID, DiffSensorDefaultValues.ratio);
    }

    public DiffSensorConfigurator(DifferentialSensorSourceValue source, int talonID, int remoteID, double ratio){
        DifferentialSensorSource = source;
        DifferentialTalonFXSensorID = talonID;
        DifferentialRemoteSensorID = remoteID;
        SensorToDifferentialRatio = ratio;
    }

}