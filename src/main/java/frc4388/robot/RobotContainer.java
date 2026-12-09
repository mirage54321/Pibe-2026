package frc4388.robot;

import java.io.File;

import com.pathplanner.lib.commands.PathPlannerAuto;
import com.ctre.phoenix6.hardware.Pigeon2;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc4388.robot.constants.Constants.ID;
import frc4388.robot.constants.Constants.OIConstants;
import frc4388.robot.subsystems.TankDrive;
import frc4388.utility.controller.DeadbandedXboxController;
import frc4388.utility.controller.XboxController;


public class RobotContainer {
    private final TankDrive tankDrive = new TankDrive();
    private final Pigeon2 gyro = new Pigeon2(ID.GYRO);
    private final DeadbandedXboxController driverController =
            new DeadbandedXboxController(OIConstants.XBOX_DRIVER_ID);

    private final SendableChooser<String> autoChooser = new SendableChooser<>();
    private Command autonomousCommand;

    public RobotContainer() {
        DriverStation.silenceJoystickConnectionWarning(true);
        configureBindings();

        tankDrive.setDefaultCommand(new RunCommand(() -> {
            
            tankDrive.drive(-driverController.getLeftY(), -driverController.getRightY());
        }, tankDrive).withName("Tank Drive Default Command"));

        configureAutoChooser();
    }

    private void configureBindings() {
        SmartDashboard.putString("Controller Binds",
                "Tank drive: left Y = left side, right Y = right side; A = reset gyro");

        new JoystickButton(driverController, XboxController.A_BUTTON)
                .onTrue(new InstantCommand(() -> gyro.setYaw(0.0)));
    }

    private void configureAutoChooser() {
        autoChooser.setDefaultOption("None", "None");
        File autosDirectory = new File(RobotBase.isReal()
                ? "/home/lvuser/deploy/pathplanner/autos"
                : "src/main/deploy/pathplanner/autos");

        String[] autos = autosDirectory.list((directory, name) -> name.endsWith(".auto"));
        if (autos != null) {
            for (String auto : autos) {
                String name = auto.substring(0, auto.length() - ".auto".length());
                autoChooser.addOption(name, name);
            }
        }

        autoChooser.onChange(name -> {
            autonomousCommand = name == null || name.equals("None")
                    ? null
                    : new PathPlannerAuto(name);
        });
        SmartDashboard.putData("Auto Chooser", autoChooser);
    }

    public Command getAutonomousCommand() {
        return autonomousCommand;
    }

    public TankDrive getTankDrive() {
        return tankDrive;
    }
}
