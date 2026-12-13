package frc.robot.spindexer;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class SpindexerSubsystem extends SubsystemBase {
    private final TalonFX motor = new TalonFX(SpindexerConst.MOTOR_ID);

    public SpindexerSubsystem() {
        motor.getConfigurator().apply(SpindexerConfig.motorConfig);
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
        moveMotorSpeed(SpindexerConfig.MOTOR_SPEED);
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

    /**
     * Gets the current angular velocity
     *
     * @return {rps} angular velocity
     */
    private double getAngularVelocity() {
        return motor.getVelocity().getValueAsDouble();
    }

    @Override
    public void initSendable(SendableBuilder builder) {
        builder.addDoubleProperty("motor speed {frac}", this::getMotorSpeed, this::moveMotorSpeed);
        builder.addDoubleProperty("angular velocity {rps}", this::getAngularVelocity, null);
    }
}
