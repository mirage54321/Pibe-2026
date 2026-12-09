






package frc4388.robot;


import org.littletonrobotics.junction.LogFileUtil;
import org.littletonrobotics.junction.LoggedRobot;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.networktables.NT4Publisher;
import org.littletonrobotics.junction.wpilog.WPILOGReader;
import org.littletonrobotics.junction.wpilog.WPILOGWriter;

import com.ctre.phoenix6.SignalLogger;

import edu.wpi.first.wpilibj.GenericHID.RumbleType;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc4388.robot.constants.BuildConstants;
import frc4388.robot.constants.Constants.SimConstants;
import frc4388.utility.DeferredBlock;
import frc4388.utility.compute.Trim;
import frc4388.utility.status.FaultReporter;









public class Robot extends LoggedRobot {
  Command m_autonomousCommand;

  private RobotContainer m_robotContainer;
  
  



  @Override
  public void robotInit() {
    
    startLogging();

    com.revrobotics.util.StatusLogger.disableAutoLogging();
    SignalLogger.enableAutoLogging(false);

    
    
    m_robotContainer = new RobotContainer();


    
    
  }



  







  @Override
  public void robotPeriodic() {   
    
    
    
    
    CommandScheduler.getInstance().run();

  }
  




  @Override
  public void disabledInit() {
  }

  @Override
  public void disabledPeriodic() {
  }

  @Override
  public void disabledExit() {
    DeferredBlock.execute();
  }

  


  @Override
  public void autonomousInit() {
    m_autonomousCommand = m_robotContainer.getAutonomousCommand();

    






    
    if (m_autonomousCommand != null) {
      m_autonomousCommand.schedule();
    }
  }

  


  @Override
  public void autonomousPeriodic() {
  }


  @Override
  public void teleopInit() {
    
    
    
    
    

    if (m_autonomousCommand != null) {
      CommandScheduler.getInstance().cancel(m_autonomousCommand);
      m_autonomousCommand.cancel();
      m_autonomousCommand.end(true);

    }
  }

  


  @Override
  public void teleopPeriodic() {
  }

  


  @Override
  public void teleopExit() { 
    Trim.dumpAll();
  }

  @Override
  public void testInit() {
    FaultReporter.printReport();
  }







  
  

  
  
  
  


  
  
  
  
  
  
  
  

  
  

  
  

  


  
  

  
  


  
  
  
  

  
  





  public void startLogging() {
    
    Logger.recordMetadata("ProjectName", BuildConstants.MAVEN_NAME);
    Logger.recordMetadata("BuildDate", BuildConstants.BUILD_DATE);
    Logger.recordMetadata("Git+SHA", BuildConstants.GIT_SHA);
    Logger.recordMetadata("GitDate", BuildConstants.GIT_DATE);
    Logger.recordMetadata("GitBranch", BuildConstants.GIT_BRANCH);
    switch (BuildConstants.DIRTY) {
      case 0:
        Logger.recordMetadata("GitDirty", "All changes committed");
        break;
      case 1:
        Logger.recordMetadata("GitDirty", "Uncomitted changes");
        break;
      default:
        Logger.recordMetadata("GitDirty", "Unknown");
        break;
    }

    
    switch (SimConstants.currentMode) {
      case REAL:
        
        Logger.addDataReceiver(new WPILOGWriter());
        Logger.addDataReceiver(new NT4Publisher());
        break;

      case SIM:
        
        Logger.addDataReceiver(new NT4Publisher());
        break;

      case REPLAY:
        
        setUseTiming(false); 
        String logPath = LogFileUtil.findReplayLog();
        Logger.setReplaySource(new WPILOGReader(logPath));
        Logger.addDataReceiver(new WPILOGWriter(LogFileUtil.addPathSuffix(logPath, "_sim")));
        break;
    }

    
    Logger.start();
  }
}