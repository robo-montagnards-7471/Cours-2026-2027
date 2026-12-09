package frc.robot;

import frc.robot.data.Config;
import frc.robot.data.StickPosition;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class Controller {
   private final XboxController hardware_controller;

    public Controller() {
        this.hardware_controller =new XboxController( Config.command_port );
    }

    public StickPosition getLeftJoystickPosition() {
        SmartDashboard.putNumber("Left joystick x", hardware_controller.getLeftX());
        SmartDashboard.putNumber("Left joystick y", hardware_controller.getLeftY());
        return new StickPosition(hardware_controller.getLeftX(), hardware_controller.getLeftY() );
    
    }
    
    public StickPosition getRightJoystickPosition() {
        SmartDashboard.putNumber("Right joystick x", hardware_controller.getRightX());
        SmartDashboard.putNumber("Right joystick y", hardware_controller.getRightY());
        return new StickPosition(hardware_controller.getRightX(), hardware_controller.getRightY() );
        
    }
}
