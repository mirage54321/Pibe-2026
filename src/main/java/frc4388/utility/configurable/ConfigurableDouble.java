package frc4388.utility.configurable;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class ConfigurableDouble {
    private double defualtValue;
    private String name;

    




    public ConfigurableDouble(String name, double defualtValue) {
        this.name = name;
        this.defualtValue = defualtValue;
        SmartDashboard.putNumber(name, defualtValue);
    }

    public double get() {
        return SmartDashboard.getNumber(name, defualtValue);
    }
    
    public void set(double value) {
        SmartDashboard.putNumber(name, value);
    }
}
