package frc.robot.components;

import edu.wpi.first.wpilibj.motorcontrol.PWMSparkFlex;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;

import frc.robot.data.Config;
import frc.robot.data.StickPosition;

public class DriveFrame {
    private final DifferentialDrive differential_drive;

    public DriveFrame() {
        PWMSparkFlex left_motor_controller = new PWMSparkFlex( Config.left_motor_port );
        left_motor_controller.setInverted( false );
        
        PWMSparkFlex right_motor_controller = new PWMSparkFlex( Config.right_motor_port );
        right_motor_controller.setInverted( true );

        differential_drive = new DifferentialDrive(left_motor_controller, right_motor_controller); 
    }

    public void singleStickDrive(final StickPosition stick) {
        differential_drive.arcadeDrive(stick.y(), stick.x());
        SmartDashboard.putData("Differential drive", differential_drive);
    }
}
