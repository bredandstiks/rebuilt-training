package frc.robot.intake;

import static edu.wpi.first.units.Units.Rotations;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class IntakeConfig {
    public static final TalonFX deployMotor = new TalonFX(IntakeConst.DEPLOY_MOTOR_ID);
    public static final TalonFX rollerMotor = new TalonFX(IntakeConst.ROLLER_MOTOR_ID);

    private static final double DEPLOY_CURRENT_LIMIT = 80.0;
    private static final double ROLLER_CURRENT_LIMIT = 80.0;

    public static final TalonFXConfiguration deployMotorConfig = new TalonFXConfiguration();
    public static final TalonFXConfiguration rollerMotorConfig = new TalonFXConfiguration();

    static {
        deployMotorConfig.MotorOutput.Inverted =
                InvertedValue.Clockwise_Positive; // TODO: Determine positive direction
        deployMotorConfig.CurrentLimits.StatorCurrentLimit = DEPLOY_CURRENT_LIMIT;
        deployMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        deployMotorConfig.SoftwareLimitSwitch.ForwardSoftLimitThreshold =
                IntakeConst.MAX_ANGLE.in(Rotations);
        deployMotorConfig.SoftwareLimitSwitch.ReverseSoftLimitEnable = true;
        deployMotorConfig.SoftwareLimitSwitch.ReverseSoftLimitThreshold =
                IntakeConst.MIN_ANGLE.in(Rotations);

        rollerMotorConfig.MotorOutput.Inverted =
                InvertedValue.Clockwise_Positive; // TODO: Determine positive direction
        rollerMotorConfig.CurrentLimits.StatorCurrentLimit = ROLLER_CURRENT_LIMIT;
        rollerMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
    }

    private IntakeConfig() {}
}
