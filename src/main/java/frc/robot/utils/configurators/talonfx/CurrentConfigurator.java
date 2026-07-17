// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Seconds;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;

import edu.wpi.first.units.CurrentUnit;
import edu.wpi.first.units.TimeUnit;


/** Automatic assigner for CurrentLimitConfigs */
public class CurrentConfigurator extends CurrentLimitsConfigs{

    public class CurrentDefaultValues{
        public static final boolean statorEnabled = true;
        public static final boolean supplyEnabled = true;

        public static final double stator = 120;
        public static final double supply = 70;
        public static final double supplyLower = 40;
        public static final double supplyTime = 1;

        public static final CurrentUnit currentUnit = Amps;
        public static final TimeUnit timeUnit = Seconds;
    }

    /**
     * All configs are set to default values.
     */
    public CurrentConfigurator(){
        this(CurrentDefaultValues.stator);
    }

    /**
     * Configurator for Current Limits. Supply Limit, SupplyLowerLimit, and SupplyTime are set to default values.
     * @param stator Stator Current Limit
     */
    public CurrentConfigurator(double stator){
        this(stator, CurrentDefaultValues.supply);
    }

    /**
     * Configurator for Current Limits. SupplyLowerLimit and SupplyTime are set to default values.
     * @param stator Stator Current Limit
     * @param supply Supply Current Limit
     */
    public CurrentConfigurator(double stator, double supply){
        this(stator, supply, CurrentDefaultValues.supplyLower);
    }

    /**
     * Configurator for Current Limits. SupplyTime is set to default time.
     * @param stator Stator Current Limit
     * @param supply Supply Current Limit
     * @param supplyLower Supply Current Lower Limit
     */
    public CurrentConfigurator(double stator, double supply, double supplyLower){
        this(stator, supply, supplyLower, CurrentDefaultValues.supplyTime);
    }

    /**
     * Configurator for Current Limits. SupplyTime is set to default time.
     * @param stator Stator Current Limit
     * @param supply Supply Current Limit
     * @param supplyLower Supply Current Lower Limit
     */
    public CurrentConfigurator(double stator, double supply, double supplyLower, double supplyTime){
        this(CurrentDefaultValues.currentUnit, stator, supply, supplyLower, CurrentDefaultValues.timeUnit, supplyTime);
    }

    /**
     * Configurator for Current Limits. Current Limtis automatically Enabled.
     * @param currentUnit CurrentUnit Value
     * @param stator Stator Current Limit
     * @param supply Supply Current Limit
     * @param supplyLower Supply Current Lower Limit
     * @param timeUnit TimeUnit Value
     * @param supplyTime Supply Current Lower Time
     */
    public CurrentConfigurator(CurrentUnit currentUnit, 
                               double stator,
                               double supply, double supplyLower, 
                               TimeUnit timeUnit, double supplyTime){
        this(currentUnit, CurrentDefaultValues.statorEnabled, stator, CurrentDefaultValues.supplyEnabled, supply, supplyLower, timeUnit, supplyTime);
    }

    /**
     * Configurator for Current Limits. Allows for Current Limits to be Enabled/Disabled. Values are set to default.
     * @param statorEnabled
     * @param supplyEnabled
     */
    public CurrentConfigurator(boolean statorEnabled, boolean supplyEnabled){
        this(statorEnabled, CurrentDefaultValues.stator, supplyEnabled, CurrentDefaultValues.supply, CurrentDefaultValues.supplyLower, CurrentDefaultValues.supplyTime);
    }

    /**
     * Configurator for Current Limits. CurrentUnit set to Amps and TimeUnit set to Seconds.
     * @param statorEnabled Enable Stator Current Limit
     * @param stator Stator Current Limit
     * @param supplyEnabled Enable Supply Current Limit
     * @param supply Supply Current Limit
     * @param supplyLower Supply Current Lower Limit
     * @param supplyTime Supply Current Lower Time
     */
    public CurrentConfigurator(boolean statorEnabled, double stator,
                              boolean supplyEnabled, double supply, double supplyLower,
                              double supplyTime){
        this(CurrentDefaultValues.currentUnit, statorEnabled, stator, supplyEnabled, supply, supplyLower, CurrentDefaultValues.timeUnit, supplyTime);
    }

    /**
     * Configurator for Current Limits.
     * @param currentUnit CurrentUnit Value
     * @param statorEnabled Enable Stator Current Limit
     * @param stator Stator Current Limit
     * @param supplyEnabled Enable Supply Current Limit
     * @param supply Supply Current Limit
     * @param supplyLower Supply Current Lower Limit
     * @param timeUnit TimeUnit Value
     * @param supplyTime Supply Current Lower Time
     */
    public CurrentConfigurator(CurrentUnit currentUnit, 
                               boolean statorEnabled, double stator,
                               boolean supplyEnabled, double supply, double supplyLower, 
                               TimeUnit timeUnit, double supplyTime){
        StatorCurrentLimit = currentUnit.of(stator).in(Amps);
        StatorCurrentLimitEnable = statorEnabled;
        SupplyCurrentLimit = currentUnit.of(supply).in(Amps);
        SupplyCurrentLimitEnable = supplyEnabled;
        SupplyCurrentLowerLimit = currentUnit.of(supplyLower).in(Amps);
        SupplyCurrentLowerTime = timeUnit.of(supplyTime).in(Seconds);
    }

    /**
     * Enables or Disables Stator Current Limit.
     * @param disable Whether to disable or not
     */
    public void disableStatorLimit(boolean disable){
        StatorCurrentLimitEnable = disable ? false : true;
    }

    /**
     * Enables or Disables Supply Current Limit.
     * @param disable Whether to disable or not
     */
    public void disableSupplyLimit(boolean disable){
        SupplyCurrentLimitEnable = disable ? false : true;
    }

    /**
     * Enables or Disables Stator and Supply Current Limits.
     * @param disable Whether to disable or not
     */
    public void disableCurrentLimits(boolean disable){
        disableStatorLimit(disable);
        disableSupplyLimit(disable);
    }
}