package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp
public class TeamMemberPractice extends OpMode {

    boolean initDone;

    @Override
    public void init() {   // all classes gain access
        telemetry.addData("Init",initDone);
        initDone = true;

    }

    double squareInputWithSign(double input) {   // DEFAULT class;
        double output = input * input;

        if (output < 0) {
            output *= -1;

        }
        return output;
    }

    @Override
    public void loop() {
        telemetry.addData("Init",initDone);

        double yAxis = gamepad1.left_stick_y;

        telemetry.addData("Left Stick Y Normal",yAxis);

        yAxis = squareInputWithSign(yAxis);
        telemetry.addData("Left Stick Y Modified", yAxis);

    }
}

/*

• private- It can only be seen with the class. It cannot be accessed from
outside the class.

• (default- none specified)- only that class and other classes in the same
package (directory) can see them

• protected- It can only be seen with the class, its children, and other
classes in the same package (We’ll talk about children in chapter 14)

• public- It can be seen from everywhere. (You have seen this on init()
and loop()in your OpModes

 */
