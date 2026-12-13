package frc.robot.spindexer;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class SpindexerConfig {
    public static final TalonFXConfiguration motorConfig =
            new TalonFXConfiguration(); // does not take args
    private static final double CURRENT_LIMIT = 80.0;

    /** start() motor speed */
    public static final double MOTOR_SPEED = 0.5; // TODO: test speed

    static {
        // Positive velocity pushes fuel into feeder
        motorConfig.MotorOutput.Inverted =
                InvertedValue.Clockwise_Positive; // TODO: Determine positive direction
        motorConfig.CurrentLimits.StatorCurrentLimit = CURRENT_LIMIT;
        motorConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
    }

    private SpindexerConfig() {}
}
