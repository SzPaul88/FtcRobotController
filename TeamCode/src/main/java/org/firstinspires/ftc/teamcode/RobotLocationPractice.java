package org.firstinspires.ftc.teamcode;

public class RobotLocationPractice {
    double angle;
    double x;
    double y;

    //constructor method
    public RobotLocationPractice(double angle) {
        this.angle = angle;
    }

    public double getHeading() {
        //this method normalizes robot heading between -180 and +180
        // this is useful for calculating turn angles, especially when crossing the 0,360 boundary

        double angle = this.angle; //copy the raw angle of imu
        while (angle > 180) {
            angle -= 360; // subtract until in target range
        }
        while (angle <= -180) {
            angle +=180; // add until in target range
        }
        return angle; // return the normalized value

    }


    public void turnRobot(double angleChange) {
        angle += angleChange;

    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public double getAngle() {
        return angle;
    }



    public void changeX(double changeX) {
        x += changeX;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getX() {
        return x;
    }



    public void changeY(double changeY) {
        y += changeY;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getY() {
        return y;
    }
}
