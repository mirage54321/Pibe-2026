






package frc4388.robot.constants;

import com.ctre.phoenix6.CANBus;

import edu.wpi.first.math.Matrix;
import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.math.numbers.N1;
import edu.wpi.first.math.numbers.N3;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.RobotBase;
import frc4388.utility.compute.Trim;
import frc4388.utility.structs.Gains;
import frc4388.utility.structs.LEDPatterns;









public final class Constants {
    public static final class ID {
        public static final int FRONT_LEFT_MOTOR = 3;
        public static final int BACK_LEFT_MOTOR = 1;
        public static final int FRONT_RIGHT_MOTOR = 2;
        public static final int BACK_RIGHT_MOTOR = 4;
        public static final int GYRO = 10;

        private ID() {}
    }

    public static final CANBus RIO_CANBUS = CANBus.roboRIO();
    public static final CANBus CANIVORE_CANBUS = new CANBus("drivetrain");

    
    
    

    

    
    
    
    

    public static final class AutoConstants {
        
        public static final Gains ROT_GAINS = new Gains(8,0,0.0);
        
        
        
       

        
        

        public static final Trim X_OFFSET_TRIM =        new Trim("X Offset Trim",        Double.MAX_VALUE, -Double.MAX_VALUE,0.5, 0);
        
        public static final Trim Y_OFFSET_TRIM =        new Trim("Y Offset Trim",        Double.MAX_VALUE, -Double.MAX_VALUE, 0.5, 0);
         
        public static final double XY_TOLERANCE = 0.07; 
        public static final double ROT_TOLERANCE = 10; 

        public static final double MIN_XY_PID_OUTPUT = 0.0;
        public static final double MIN_ROT_PID_OUTPUT = 0.0;

        public static final double VELOCITY_THRESHHOLD = 0.01;

        
        public static final double STOP_VELOCITY = 0.;
    }
  

    public static final class VisionConstants { 
        public static final String LEFT_CAMERA_NAME = "CAMERA_LEFT";
        public static final String RIGHT_CAMERA_NAME = "CAMERA_RIGHT";

        public static final Transform3d LEFT_CAMERA_POS = new Transform3d(
            new Translation3d(Units.inchesToMeters(-13-9.134), -Units.inchesToMeters(10.75), Units.inchesToMeters(9.5)
            ), new Rotation3d(0,25.*(Math.PI/180.),Math.PI));
        public static final Transform3d RIGHT_CAMERA_POS = new Transform3d(
            new Translation3d(Units.inchesToMeters(-13-9.134), Units.inchesToMeters(10.75), Units.inchesToMeters(9.5)), 
            new Rotation3d(0,25.*(Math.PI/180.),Math.PI)
        );
        
        public static final double MIN_ESTIMATION_DISTANCE = 5; 

        
        
        
        
        public static final Matrix<N3, N1> kSingleTagStdDevs = VecBuilder.fill(0.5, 0.5, 4);
        public static final Matrix<N3, N1> kMultiTagStdDevs = VecBuilder.fill(0.1, 0.1, 1);
    }
   

    public static final class LEDConstants {
        public static final int LED_SPARK_ID = 8;

        public static final LEDPatterns DEFAULT_PATTERN = LEDPatterns.FOREST_RAINBOW;

        
        
        
        

        
        
        public static final LEDPatterns BAD_FLYWEEL = LEDPatterns.SOLID_GOLD;
        
        public static final LEDPatterns BAD_FLYWEEL_BADPHYS = LEDPatterns.GOLD_STROBE;

        
        public static final LEDPatterns OPREADY = LEDPatterns.SOLID_WHITE;
        
        public static final LEDPatterns OPREADY_BADPHYS = LEDPatterns.WHITE_STROBE;

        
        public static final LEDPatterns INDEXER_REVERSE = LEDPatterns.SOLID_VIOLET;

        
        public static final LEDPatterns MOTOR_STALLED = LEDPatterns.SOLID_RED;

        public static final LEDPatterns OPREADY_FEED = LEDPatterns.SOLID_BLUE;
        
    }

    public static final class OIConstants {
        public static final int XBOX_DRIVER_ID = 0;
        public static final int XBOX_OPERATOR_ID = 1;
        public static final int BUTTONBOX_ID = 2;
        public static final int XBOX_PROGRAMMER_ID = 3;
        public static final double LEFT_AXIS_DEADBAND = 0.1;

    }



    
    public static class SimConstants {
        public static final Mode simMode = Mode.SIM;
        public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;

        public static enum Mode {
            
            REAL,

            
            SIM,

            
            REPLAY
        }
    }
}
