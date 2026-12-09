



package frc4388.utility.structs;


public class Gains {
    public double kP;
    public double kI;
    public double kD;
    public double kF;
    public int kIZone;
    public double kPeakOutput;
    public double kMaxOutput;
    public double kMinOutput;

    








    public Gains(double kP, double kI, double kD, double kF, int kIZone, double kPeakOutput) {
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
        this.kF = kF;
        this.kIZone = kIZone;
        this.kPeakOutput = kPeakOutput;
        this.kMaxOutput = kPeakOutput;
        this.kMinOutput = -kPeakOutput;
    }

    







    public Gains(double kP, double kI, double kD, double kF, int kIZone) {
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
        this.kF = kF;
        this.kIZone = kIZone;
        this.kPeakOutput = 1.0;
        this.kMaxOutput = 1.0;
        this.kMinOutput = -1.0;
    }

    public Gains(double kP, double kI, double kD) {
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
    }

    









    public Gains(double kP, double kI, double kD, double kF, int kIZone, double kMaxOutput, double kMinOutput) {
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
        this.kF = kF;
        this.kIZone = kIZone;
        this.kMaxOutput = kMaxOutput;
        this.kMinOutput = kMinOutput;
        this.kPeakOutput = (Math.abs(kMinOutput) > Math.abs(kMaxOutput)) ? Math.abs(kMinOutput) : Math.abs(kMaxOutput);
    }    
}