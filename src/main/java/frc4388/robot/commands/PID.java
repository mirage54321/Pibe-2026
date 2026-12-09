



package frc4388.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc4388.utility.structs.Gains;

public abstract class PID extends Command {
	protected Gains  gains;
	private   double output    = 0;
	private   double tolerance = 0;

	
	public PID(double kp, double ki, double kd, double kf, double tolerance) {
		gains          = new Gains(kp, ki, kd, kf, 0);
		this.tolerance = tolerance;
	}

	public PID(Gains gains, double tolerance) {
		this.gains     = gains;
		this.tolerance = tolerance;
	}

	
	public abstract double getError();
	
	
	public abstract void runWithOutput(double output);

	
	@Override 
	public final void initialize() {
		output = 0;
	}

	private double prevError, cumError = 0;
	
	
	@Override 
	public final void execute() {
		double error = getError();
		cumError += error * .02; 
		double delta = error - prevError;

		output = error * gains.kP;
		output += cumError * gains.kI;
		output += delta * gains.kD;
		output += gains.kF;

		runWithOutput(output);
	}

	
	@Override
	public final boolean isFinished() {
		return Math.abs(getError()) < tolerance;
	}
}
