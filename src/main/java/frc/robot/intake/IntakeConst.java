package frc.robot.intake;

import static edu.wpi.first.units.Units.Degrees;

import edu.wpi.first.units.measure.Angle;

public class IntakeConst {
    public static final int GEAR_RATIO = 96; // TODO: find actual ratio
    public static final Angle MIN_ANGLE = Degrees.of(0.0);
    public static final Angle MAX_ANGLE = Degrees.of(128.26);
    public static final int DEPLOY_MOTOR_ID = -1; // TODO: find motor id
    public static final int ROLLER_MOTOR_ID = -1; // TODO: find motor id
    public static final double ROLLER_MOTOR_SPEED = 0.5; // TODO: fine tune

    private IntakeConst() {}
}
