package org.firstinspires.ftc.teamcode;

//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

//@Disabled
@TeleOp
public class UseRobotLocationOpMode extends OpMode {
    RobotLocationPractice robotLocationPracticeAngle = new RobotLocationPractice(0);
    RobotLocationPractice robotLocationPracticeX = new RobotLocationPractice(0);
    RobotLocationPractice robotLocationPracticeY = new RobotLocationPractice(0);


    @Override
    public void init() {
        robotLocationPracticeAngle.setAngle(0);
        robotLocationPracticeX.setX(0);
        robotLocationPracticeY.setY(0);
    }

    @Override
    public void loop() {
        if (gamepad1.a) {
            robotLocationPracticeAngle.turnRobot(0.1);

        }
        else if (gamepad1.b) {
            robotLocationPracticeAngle.turnRobot(-0.1);

        }

        if (gamepad1.dpad_left) {
            robotLocationPracticeX.changeX(0.1);
        }
        else if (gamepad1.dpad_right) {
            robotLocationPracticeX.changeX(-0.1);
        }

        if (gamepad1.dpad_up) {
            robotLocationPracticeY.changeY(0.1);
        }
        else if (gamepad1.dpad_down) {
            robotLocationPracticeY.changeY(-0.1);
        }


        telemetry.addData("Heading", robotLocationPracticeAngle.getHeading());
        telemetry.addData("Angle", robotLocationPracticeAngle.getAngle());
        telemetry.addData("X value", robotLocationPracticeX.getX());
        telemetry.addData("Y value", robotLocationPracticeY.getY());
    }

}
