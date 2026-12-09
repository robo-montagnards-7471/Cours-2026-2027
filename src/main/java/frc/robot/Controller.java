package frc.robot;

import frc.robot.data.Config;
import frc.robot.data.StickPosition;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;


public class Controller {
    private final XboxController hardware_Controller;

    public Controller(){
        this.hardware_Controller = new XboxController(Config.command_port);
    }
    
    public StickPosition getLeftJoystickPosition(){
        SmartDashboard.putNumber("Left Joystick X", hardware_Controller.getLeftX());
        SmartDashboard.putNumber("Left Joystick Y", hardware_Controller.getLeftY());
        return new StickPosition(hardware_Controller.getLeftX(), hardware_Controller.getLeftY());
    }

      public StickPosition getRightJoystickPosition(){
        SmartDashboard.putNumber("Right Joystick X", hardware_Controller.getRightX());
        SmartDashboard.putNumber("Right Joystick Y", hardware_Controller.getRightY());
        return new StickPosition(hardware_Controller.getRightX(), hardware_Controller.getRightY());
    }
    
}
