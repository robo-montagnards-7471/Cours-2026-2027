package frc.robot.components;

import edu.wpi.first.wpilibj.motorcontrol.PWMSparkFlex;
import frc.robot.data.Config;
import edu.wpi.first.wpilibj.drive.DifferentDrive;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;


public class DriveFrame {
    private final DifferentDrive differential_drive;

    public DriveFrame() {
        PWMSparkFlex left_motor_controller = new PWMSparkFlex(Config.left_motor_port);
        left_motor_controller.setInverted(false);

        PWMSparkFlex right_motor_controller = new PWMSparkFlex(Config.right_motor_port);
        left_motor_controller.setInverted(true);

        differential_drive = new DifferentialDrive(left_motor_controller, right_motor_controller);
    }

    public void singleStickDrive(final StickPosition stick){
        differential_drive.arcardeDrive (stick.y(), stick.x());
        SmartDashboard.putData(key:"differential drive", differential_drive);
    }
}
