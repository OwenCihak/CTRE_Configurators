// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Millimeters;
import static edu.wpi.first.units.Units.RotationsPerSecond;

import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.configs.CANdiConfiguration;
import com.ctre.phoenix6.configs.CANdleConfiguration;
import com.ctre.phoenix6.configs.CANrangeConfiguration;
import com.ctre.phoenix6.configs.Pigeon2Configuration;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.configs.TalonFXSConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.CANdi;
import com.ctre.phoenix6.hardware.CANdle;
import com.ctre.phoenix6.hardware.CANrange;
import com.ctre.phoenix6.hardware.Pigeon2;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.hardware.TalonFXS;
import com.ctre.phoenix6.signals.DifferentialSensorSourceValue;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorArrangementValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.signals.S1CloseStateValue;
import com.ctre.phoenix6.signals.S1FloatStateValue;
import com.ctre.phoenix6.signals.SensorDirectionValue;
import com.ctre.phoenix6.signals.StripTypeValue;
import com.ctre.phoenix6.signals.UpdateModeValue;
import com.ctre.phoenix6.signals.VBatOutputModeValue;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.utils.configurators.cancoder.MagnetSensorConfigurator;
import frc.robot.utils.configurators.candi.DIOConfigurator;
import frc.robot.utils.configurators.candi.PWMConfigurator;
import frc.robot.utils.configurators.candi.QuadratureConfigurator;
import frc.robot.utils.configurators.candle.CANdleFeaturesConfigurator;
import frc.robot.utils.configurators.candle.LEDConfigurator;
import frc.robot.utils.configurators.canrange.FovConfigurator;
import frc.robot.utils.configurators.canrange.ProximityConfigurator;
import frc.robot.utils.configurators.canrange.ToFConfigurator;
import frc.robot.utils.configurators.canrange.FovConfigurator.FoVDefaultValues;
import frc.robot.utils.configurators.pigeon2.GyroTrimConfigurator;
import frc.robot.utils.configurators.pigeon2.MountConfigurator;
import frc.robot.utils.configurators.pigeon2.Pigeon2FeauturesConfigurator;
import frc.robot.utils.configurators.talonfx.AudioConfigurator;
import frc.robot.utils.configurators.talonfx.ClosedLoopConfigurator;
import frc.robot.utils.configurators.talonfx.CurrentConfigurator;
import frc.robot.utils.configurators.talonfx.DiffConstantsConfigurator;
import frc.robot.utils.configurators.talonfx.DiffSensorConfigurator;
import frc.robot.utils.configurators.talonfx.FeedbackConfigurator;
import frc.robot.utils.configurators.talonfx.HardwareLimitConfigurator;
import frc.robot.utils.configurators.talonfx.MotionMagicConfigurator;
import frc.robot.utils.configurators.talonfx.MotorOutputConfigurator;
import frc.robot.utils.configurators.talonfx.RampConfigurator;
import frc.robot.utils.configurators.talonfx.SoftwareLimitConfigurator;
import frc.robot.utils.configurators.talonfx.VoltageConfigurator;
import frc.robot.utils.configurators.talonfx.pid.controlPIDs.MotionMagicPIDConfigurator;
import frc.robot.utils.configurators.talonfx.pid.controlPIDs.PositionPIDConfigurator;
import frc.robot.utils.configurators.talonfx.pid.controlPIDs.VelocityPIDConfigurator;

public class ExampleMechanism extends SubsystemBase {
  /** Creates a new RotationalMechanism. */

  private final TalonFX motor;
  private final CANcoder encoder;
  private final CANrange sensor;
  private final CANdle leds;
  private final CANdi io;
  private final Pigeon2 gyro;
  private final TalonFXS fxs;

  private final PositionVoltage postion;
  private final MotionMagicVoltage motionMagic;
  private final VelocityVoltage velocity;

  private CurrentState currentState;
  private WantedState wantedState;

  public ExampleMechanism() {
    motor = new TalonFX(0);
    encoder = new CANcoder(1);
    sensor = new CANrange(2);
    leds = new CANdle(3);
    io = new CANdi(4);
    gyro = new Pigeon2(5);
    fxs = new TalonFXS(6);

    postion = new PositionVoltage(Degrees.of(0));
    motionMagic = new MotionMagicVoltage(Degrees.of(0));
    velocity = new VelocityVoltage(RotationsPerSecond.of(0));

    wantedState = WantedState.POSITION;
    currentState = CurrentState.OFF;

    applyConfigs();
  }

  public enum WantedState{
    OFF,
    POSITION,
    MOTION_MAGIC,
    VELOCITY
  }

  public enum CurrentState{
    OFF,
    POSITION,
    MOTION_MAGIC,
    VELOCITY
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    currentState = handleStateTransitions();
    applyStates();
  }

  /**
   * Applies Full Motor Configs to the Motor
   */
  private void applyConfigs(){
    motor.getConfigurator().apply(motorConfigs());
    encoder.getConfigurator().apply(encoderConfigs());
    sensor.getConfigurator().apply(sensorConfigs());
    leds.getConfigurator().apply(ledConfigs());
    io.getConfigurator().apply(ioConfigs());
    gyro.getConfigurator().apply(gyroConfigs());
    fxs.getConfigurator().apply(fxsConfigs());
  }

  /**
   * 
   * @return Full Motor Configs for this Subsystem
   */
  private TalonFXConfiguration motorConfigs(){
    TalonFXConfiguration configs = new TalonFXConfiguration();

    configs.CurrentLimits = new CurrentConfigurator(120, 70, 40);
    configs.Slot0 = new PositionPIDConfigurator(0, 0, 0, 0, 0, GravityTypeValue.Arm_Cosine).toSlot0();
    configs.Slot1 = new MotionMagicPIDConfigurator(0, 0, 0, 0, 0, 0, 0, GravityTypeValue.Arm_Cosine).toSlot1();
    configs.Slot2 = new VelocityPIDConfigurator(0, 0, 0, 0, 0).toSlot2();
    configs.MotorOutput = new MotorOutputConfigurator(InvertedValue.CounterClockwise_Positive, NeutralModeValue.Brake);
    configs.Feedback = new FeedbackConfigurator(1, 1, FeedbackSensorSourceValue.FusedCANcoder, encoder.getDeviceID());
    configs.MotionMagic = new MotionMagicConfigurator(0, 0, 0);
    configs.SoftwareLimitSwitch = new SoftwareLimitConfigurator(Degrees, true, 180, true, -180);
    configs.Voltage = new VoltageConfigurator(12, -12);
    configs.Audio = new AudioConfigurator(true, true);
    configs.ClosedLoopGeneral = new ClosedLoopConfigurator(true);
    configs.ClosedLoopRamps = new RampConfigurator(0.05).toClosedLoop();
    configs.OpenLoopRamps = new RampConfigurator(0.2).toOpenLoop();
    configs.HardwareLimitSwitch = new HardwareLimitConfigurator();
    configs.DifferentialConstants = new DiffConstantsConfigurator(12);
    configs.DifferentialSensors = new DiffSensorConfigurator(DifferentialSensorSourceValue.RemoteCANcoder, 0, 1);

    return configs;
  }

  private CANcoderConfiguration encoderConfigs(){
    CANcoderConfiguration configs = new CANcoderConfiguration();

    configs.MagnetSensor = new MagnetSensorConfigurator(Degrees, 0, 0, SensorDirectionValue.CounterClockwise_Positive);

    return configs;
  }

  private CANrangeConfiguration sensorConfigs(){
    CANrangeConfiguration configs = new CANrangeConfiguration();

    configs.FovParams = new FovConfigurator(FoVDefaultValues.centerX, 5, 10, FoVDefaultValues.rangeY);
    configs.ProximityParams = new ProximityConfigurator(Millimeters, 0, 0);
    configs.ToFParams = new ToFConfigurator(UpdateModeValue.ShortRange100Hz);

    return configs;
  }

  private CANdleConfiguration ledConfigs(){
    CANdleConfiguration configs = new CANdleConfiguration();

    configs.LED = new LEDConfigurator(0.67, StripTypeValue.RGB);
    configs.CANdleFeatures = new CANdleFeaturesConfigurator(VBatOutputModeValue.On);

    return configs;
  }

  private CANdiConfiguration ioConfigs(){
    CANdiConfiguration configs = new CANdiConfiguration();

    configs.PWM1 = new PWMConfigurator(0.2, 0, true).toPWM1();
    configs.PWM2 = new PWMConfigurator(0, 0.69, false).toPWM2();
    configs.DigitalInputs = new DIOConfigurator(S1FloatStateValue.PullHigh, S1CloseStateValue.CloseWhenLow);
    configs.Quadrature = new QuadratureConfigurator(8000);

    return configs;
  }

  private Pigeon2Configuration gyroConfigs(){
    Pigeon2Configuration configs = new Pigeon2Configuration();

    configs.GyroTrim = new GyroTrimConfigurator(0.09, 0.07);
    configs.MountPose = new MountConfigurator(1, 15, 0.02);
    configs.Pigeon2Features = new Pigeon2FeauturesConfigurator();

    return configs;
  }

  private TalonFXSConfiguration fxsConfigs(){
    TalonFXSConfiguration configs = new TalonFXSConfiguration();

    configs.Commutation.MotorArrangement = MotorArrangementValue.Minion_JST;
  
    return configs;
  }

  private CurrentState handleStateTransitions(){
    return switch (wantedState) {
        case OFF -> CurrentState.OFF;
        case POSITION -> CurrentState.POSITION;
        case MOTION_MAGIC -> CurrentState.MOTION_MAGIC;
        case VELOCITY -> CurrentState.VELOCITY;
    };
  }

  private void applyStates(){
    switch (currentState) {
      case OFF -> motor.stopMotor();
      case POSITION -> motor.setControl(postion.withPosition(Degrees.of(0)).withSlot(0));
      case MOTION_MAGIC -> motor.setControl(motionMagic.withPosition(Degrees.of(0)).withSlot(1));
      case VELOCITY -> motor.setControl(velocity.withVelocity(RotationsPerSecond.of(0)).withSlot(2));
    }
  }
}