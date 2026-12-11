package org.firstinspires.ftc.teamcode;

//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

//@Disabled // to stop the code
@TeleOp // @TeleOp or @Autonomous
public class HelloWorld extends OpMode {
    @Override
    public void init() {
        telemetry.addData("Hello", "World");  // comment, nice
    }

    @Override
    public void loop() {
        /*
        Hey, thx for help, but change the hello world in hello name
         */
    }
}
