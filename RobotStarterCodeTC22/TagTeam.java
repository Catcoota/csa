import kareltherobot.*;
public class TagTeam implements Directions {
    public static void turnRight(Robot robot){
        for (int i=0; i<3; i++){
            robot.turnLeft();}
    }

    public static void makeLine(Robot robot, int length){
        for (int i=0; i<length; i++){
            robot.move();
            robot.putBeeper();
        }
    }

    public static void climbStairs(Robot robot){
        robot.putBeeper();
        for (int i = 0; i<4; i++){
            makeLine(robot, 2);
            turnRight(robot);
            makeLine(robot, 3);
            robot.turnLeft();
        }
    }

    public static void makePeak(Robot robot) {
        for (int i = 0; i < 4; i ++) {
            turnRight(robot);
            robot.move();
            // r.putBeeper();
            robot.turnLeft();
            robot.move();
            robot.putBeeper();
        }
 
        turnRight(robot);
 
        for (int i = 0; i < 3; i ++) {
            turnRight(robot);
            robot.move();
            // r.putBeeper();
            robot.turnLeft();
            robot.move();
            robot.putBeeper();
        }
    }
 

    public static void thirdMethod(Robot robot){
        makeLine(robot, 5);
        turnRight(robot);
        makeLine(robot, 2);
        makePeak(robot,2);
        makeLine(robot, 2);
 
 
    }
 


    public static void main(String args[]){
        Robot robot = new Robot(9,9,South, 70);
        World.setVisible(true);
        World.setSize(20,20);
        World.setDelay(10);
        //climbStairs(robot);
        //makePeak(robot);
        thirdMethod(robot);
    }

}
