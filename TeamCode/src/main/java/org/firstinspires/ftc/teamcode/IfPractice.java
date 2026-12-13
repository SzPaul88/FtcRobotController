package org.firstinspires.ftc.teamcode;

//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

//@Disabled
@TeleOp
public class IfPractice extends OpMode {
    @Override
    public void init() {

    }

    @Override
    public void loop() {
        boolean aButton = gamepad1.a;  // press True, unpress False
        double motorSpeed = gamepad1.left_stick_y;


        if (!aButton) {
            telemetry.addData("X button","Not Pressed");
            motorSpeed *= 0.5;
        }
        else {
            telemetry.addData("X button", "Pressed");
        }
            telemetry.addData("X button state",aButton);



        if (motorSpeed < 0.1 && motorSpeed > -0.1) {
            telemetry.addData("Left Stick Y", "In Dead Zone");
        }
        else {
            if (motorSpeed < 0) {
                telemetry.addData("Left Stick Y", "Negative");
            } else if (motorSpeed > 0) {
                telemetry.addData("Left Stick Y", "Positive");
            } else {
                telemetry.addData("Left Stick Y", motorSpeed);
            }
        }
        telemetry.addData("Left Stick Value", motorSpeed);
    }
}

/*

AND - && if (leftY < 0.5 && leftY > 0) {
OR - || if (leftY < 0 || rightY < 0) {
NOT - ! if (!clawClosed) {


 */