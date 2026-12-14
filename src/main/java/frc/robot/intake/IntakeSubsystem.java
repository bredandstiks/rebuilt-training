package frc.robot.intake;

import static edu.wpi.first.units.Units.Rotations;

import com.ctre.phoenix6.controls.MotionMagicVoltage;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeSubsystem extends SubsystemBase {
    public IntakeSubsystem() {
        IntakeConfig.deployMotor.getConfigurator().apply(IntakeConfig.deployMotorConfig);
        IntakeConfig.rollerMotor.getConfigurator().apply(IntakeConfig.deployMotorConfig);

        IntakeConfig.deployMotor.setPosition(IntakeConst.MAX_ANGLE.in(Rotations));
    }

    /**
     * moves the motor at a speed
     *
     * @param spd {frac} speed to move roller motor
     */
    public void moveMotorSpeed(double spd) {
        IntakeConfig.rollerMotor.set(spd);
    }

    /** starts rollers at the speed in IntakeConst */
    public void rollersOn() {
        moveMotorSpeed(IntakeConst.ROLLER_MOTOR_SPEED);
    }

    /** turns off rollers */
    public void rollersOff() {
        moveMotorSpeed(0);
    }

    /**
     * moves the rollers at the defined speed in reverse; e.g. spd = 1 runs moveMotorSpeed(-1);
     *
     * @param spd
     */
    public void rollersReverse(double spd) {
        moveMotorSpeed(-spd);
    }

    /**
     * sets the deploy motor to a certain angle
     *
     * @param angle the angle to set the motor to
     */
    public void moveAngle(Angle angle) {
        Angle targetAngle =
                Rotations.of(
                        MathUtil.clamp(
                                angle.in(Rotations),
                                IntakeConst.MIN_ANGLE.in(Rotations),
                                IntakeConst.MAX_ANGLE.in(Rotations)));

        IntakeConfig.deployMotor.setControl(new MotionMagicVoltage(targetAngle));
    }

    /** Moves the deploy motor to the mimimum angle */
    public void moveDown() {
        moveAngle(IntakeConst.MIN_ANGLE);
    }

    /** Moves the deploy motor to the maximum angle */
    public void moveUp() {
        moveAngle(IntakeConst.MAX_ANGLE);
    }

    /** Deploys the intake by moving down rollers and turning them on */
    public void deploy() {
        moveDown();
        rollersOn();
    }

    /** Stows intake by moving up rollers and turning them off */
    public void stow() {
        moveUp();
        rollersOff();
    }

    public double getAngle() {
        return IntakeConfig.deployMotor.getPosition().getValueAsDouble();
    }

    @Override
    public void initSendable(SendableBuilder builder) {
        builder.addDoubleProperty(
                "deploy motor position",
                this::getAngle,
                n -> {
                    moveAngle(Rotations.of(n));
                });
    }
}
