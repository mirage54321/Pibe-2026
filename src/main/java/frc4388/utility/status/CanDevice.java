package frc4388.utility.status;

import java.util.ArrayList;
import java.util.List;

import frc4388.utility.status.Status.ReportLevel;

public class CanDevice {
    public static List<CanDevice> devices = new ArrayList<>();

    public String name;
    public int id;
    
    public CanDevice(String name, int id) {
        this.name = name;
        this.id = id;

        devices.add(this);
    }


    private boolean isAlive() {
        return true; 
    }

    public String getName() {
        return "CAN ID " + this.id + " ( " + this.name + " ) ";
    }

    public void Log(String str){
        System.out.println(getName() + " - " + str);
    }

    
    

    

    
    

    public Status diagnosticStatus() {
        Status s = new Status();
        
        s.addReport(ReportLevel.INFO, "Add CAN magic here");
        boolean isAlive = isAlive();
        s.addReport(isAlive ? ReportLevel.INFO : ReportLevel.ERROR, "Is Alive: " + isAlive);

        return s;
    }


    public Object getId() {
        return id;        
    }

    
}
