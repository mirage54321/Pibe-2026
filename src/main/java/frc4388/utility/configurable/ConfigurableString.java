package frc4388.utility.configurable;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class ConfigurableString {
    private String defualtValue;
    private String name;

    





    public ConfigurableString(String name, String defualtValue) {
        this.name = name;
        this.defualtValue = defualtValue;
        SmartDashboard.putString(name, defualtValue);
    }

    public String get() {
        return SmartDashboard.getString(name, defualtValue);
    }

}
