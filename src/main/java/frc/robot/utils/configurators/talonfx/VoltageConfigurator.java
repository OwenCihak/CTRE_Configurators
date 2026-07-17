// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.utils.configurators.talonfx;

import static edu.wpi.first.units.Units.Seconds;
import static edu.wpi.first.units.Units.Volts;

import com.ctre.phoenix6.configs.VoltageConfigs;

import edu.wpi.first.units.TimeUnit;
import edu.wpi.first.units.VoltageUnit;

/** Automatic assigner for VolatgeConfigs */
public class VoltageConfigurator extends VoltageConfigs{

    public class VoltageDefaultValues{
        public static final double peakForwardVoltage = 16;
        public static final double peakReverseVoltage = -16;
        public static final double timeConstant = 0;

        public static final VoltageUnit voltageUnit = Volts;
        public static final TimeUnit timeUnit = Seconds;
    }

    /**
     * Configurator for Phoenix 6 VoltageConfigs. All values are set to default.
     */
    public VoltageConfigurator(){
        this(VoltageDefaultValues.peakForwardVoltage, VoltageDefaultValues.peakReverseVoltage);
    }

    /**
     * Configurator for Phoenix 6 VoltageConfigs. VoltageUnit is set to Volts and Time Constant is set to 0 Seconds.
     * @param peakForwardVoltage Highest Posssible Voltage
     * @param peakReverseVoltage Lowest Possible Voltage
     */
    public VoltageConfigurator(double peakForwardVoltage, double peakReverseVoltage){
        this(peakForwardVoltage, peakReverseVoltage, VoltageDefaultValues.timeConstant);
    }

    /**
     * Configurator for Phoenix 6 VoltageConfigs. Time Constant is set to 0 Seconds.
     * @param unit Unit of Voltage
     * @param peakForwardVoltage Highest Posssible Voltage
     * @param peakReverseVoltage Lowest Possible Voltage
     */
    public VoltageConfigurator(VoltageUnit unit, double peakForwardVoltage, double peakReverseVoltage){
        this(unit, peakForwardVoltage, peakReverseVoltage, VoltageDefaultValues.timeConstant);
    }

    /**
     * Configurator for Phoenix 6 VoltageConfigs. TimeUnit is set to Seconds.
     * @param peakForwardVoltage Highest Posssible Voltage
     * @param peakReverseVoltage Lowest Possible Voltage
     * @param timeConstant Supply Voltage Time Constant
     */
    public VoltageConfigurator(double peakForwardVoltage, double peakReverseVoltage, 
                               double timeConstant){
        this(VoltageDefaultValues.voltageUnit, peakForwardVoltage, peakReverseVoltage, timeConstant);
    }

    /**
     * Configurator for Phoenix 6 VoltageConfigs. TimeUnit is set to Seconds.
     * @param peakForwardVoltage Highest Posssible Voltage
     * @param peakReverseVoltage Lowest Possible Voltage
     * @param unit Unit of Time
     * @param timeConstant Supply Voltage Time Constant
     */
    public VoltageConfigurator(double peakForwardVoltage, double peakReverseVoltage, 
                               TimeUnit unit, double timeConstant){
        this(VoltageDefaultValues.voltageUnit, peakForwardVoltage, peakReverseVoltage, unit, timeConstant);
    }

    /**
     * Configurator for Phoenix 6 VoltageConfigs. TimeUnit is set to Seconds.
     * @param unit Unit of Voltage
     * @param peakForwardVoltage Highest Posssible Voltage
     * @param peakReverseVoltage Lowest Possible Voltage
     * @param timeConstant Supply Voltage Time Constant
     */
    public VoltageConfigurator(VoltageUnit unit, double peakForwardVoltage, double peakReverseVoltage, 
                               double timeConstant){
        this(VoltageDefaultValues.voltageUnit, peakForwardVoltage, peakReverseVoltage, VoltageDefaultValues.timeUnit, timeConstant);
    }

    /**
     * Configurator for Phoenix 6 VoltageConfigs.
     * @param voltageUnit Unit of Voltage
     * @param peakForwardVoltage Highest Posssible Voltage
     * @param peakReverseVoltage Lowest Possible Voltage
     * @param timeUnit Unit of Time
     * @param timeConstant Supply Voltage Time Constant
     */
    public VoltageConfigurator(VoltageUnit voltageUnit, double peakForwardVoltage, double peakReverseVoltage, 
                               TimeUnit timeUnit, double timeConstant){
        PeakForwardVoltage = voltageUnit.of(peakForwardVoltage).in(Volts);
        PeakReverseVoltage = voltageUnit.of(peakReverseVoltage).in(Volts);
        SupplyVoltageTimeConstant = timeUnit.of(timeConstant).in(Seconds);
    }

}