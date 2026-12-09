package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp
public class VariablesPractice extends OpMode {
    @Override
    public void init() {
        int teamNumber = 19034;
        double motorSpeed = 0.75;
        boolean clawClosed = true;
        String teamName = "RoboAS";
        int motorAngle = 90;

        telemetry.addData("Team number", teamNumber);
        telemetry.addData("Motor speed", motorSpeed);
        telemetry.addData("Is the claw closed?", clawClosed);
        telemetry.addData("Teamname", teamName);
        telemetry.addData("Motor angle", motorAngle);

    }

    @Override
    public void loop() {

    }
}
