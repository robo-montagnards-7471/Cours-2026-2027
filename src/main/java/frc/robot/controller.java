package frc.robot;

import frc.robot.data.StickPosition;
import frc.robot.data.Config;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class controller {
    private final XboxController hardware_controller;

    public Controller() {
        this.hardware_controller =new XboxController(Config.command_port);
    }

    public StickPosition getLeftJoystickPosition() {
        SmartDashboard.putNumber(key:"Left Joystick X", hardware_controller.getLeftx());
        SmartDashboard.putNumber(key:"Left Joystick y", hardware_controller.getLeftY());
        return new StickPosition(hardware_controller.getLeftX(),hardware_controller.getLeftY());
    }

    public StickPosition getrightJoystickPosition() {
        SmartDashboard.putNumber(key:"Right Joystick X", hardware_controller.getRightx());
        SmartDashboard.putNumber(key:"Right Joystick y", hardware_controller.getRightY());
        return new StickPosition(hardware_controller.getRightX(),hardware_controller.getRightY());
    }
}