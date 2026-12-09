package frc4388.robot.subsystems;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc4388.robot.constants.Constants.ID;


public class TankDrive extends SubsystemBase {
    private static final double MAX_OUTPUT = 0.8;

    private final TalonSRX frontLeft = new TalonSRX(ID.FRONT_LEFT_MOTOR);
    private final TalonSRX backLeft = new TalonSRX(ID.BACK_LEFT_MOTOR);
    private final TalonSRX frontRight = new TalonSRX(ID.FRONT_RIGHT_MOTOR);
    private final TalonSRX backRight = new TalonSRX(ID.BACK_RIGHT_MOTOR);

    
    public void drive(double left, double right) {
        setLeft(clamp(left));
        setRight(clamp(right));
    }

    
    public void stop() {
        drive(0.0, 0.0);
    }

    private void setLeft(double output) {
        frontLeft.set(ControlMode.PercentOutput, output);
        backLeft.set(ControlMode.PercentOutput, output);
    }

    private void setRight(double output) {
        
        double invertedOutput = -output;
        frontRight.set(ControlMode.PercentOutput, invertedOutput);
        backRight.set(ControlMode.PercentOutput, invertedOutput);
    }

    private static double clamp(double output) {
        return Math.max(-MAX_OUTPUT, Math.min(MAX_OUTPUT, output));
    }
}
