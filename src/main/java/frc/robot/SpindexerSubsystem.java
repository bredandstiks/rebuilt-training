package frc.robot;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class SpindexerSubsystem extends SubsystemBase {
    private final TalonFX motor = new TalonFX(-1); // TODO: Get motor ID
    private static final TalonFXConfiguration motorConfig =
            new TalonFXConfiguration(); // does not take args

    static {
        // Positive velocity pushes fuel into feeder
        motorConfig.MotorOutput.Inverted =
                InvertedValue.Clockwise_Positive; // TODO: Determine positive direction
        motorConfig.CurrentLimits.StatorCurrentLimit = 80.0;
        motorConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
    }

    public SpindexerSubsystem() {
        motor.getConfigurator().apply(motorConfig);
    }

    /**
     * Moves the spindexer motor.
     *
     * @param speed {frac} speed to move the motor at
     */
    public void moveMotorSpeed(double speed) {
        motor.set(speed);
    }

    /** Starts the spindexer at 0.5 speed. */
    public void start() {
        moveMotorSpeed(0.5);
    }

    /** Stops the spindexer. */
    public void stop() {
        moveMotorSpeed(0.0);
    }

    /**
     * Gets the current spindexer velocity.
     *
     * @return {frac} motor velocity.
     */
    private double getMotorSpeed() {
        return motor.get();
    }

    @Override
    public void initSendable(SendableBuilder builder) {
        builder.addDoubleProperty("motor speed {frac}", this::getMotorSpeed, this::moveMotorSpeed);
    }
}
