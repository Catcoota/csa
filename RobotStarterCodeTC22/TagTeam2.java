import kareltherobot.*;
public class TagTeam2 implements Directions {
   public static void turnRight(Robot robot){
       for (int i=0;i<3;i++){
           robot.turnLeft();
       }
   }


   public static void makeLine(Robot robot,int length){
       for (int i=0;i<length;i++){
           robot.move();
           robot.putBeeper();
          
          
       }
   }


   public static void climbStairs(Robot robot){
       for (int i=0;i<4;i++){
           makeLine(robot, 2);
           turnRight(robot);
           makeLine(robot, 3);
           robot.turnLeft();
       }
   }


   public static void makePeak(Robot r, int base){
           for (int i = 0; i < base/2; i ++) {
               turnRight(r);
               r.move();
               // r.putBeeper();
               r.turnLeft();
               r.move();
               r.putBeeper();
           }
   
           turnRight(r);
   
           for (int i = 0; i < base/2; i ++) {
               turnRight(r);
               r.move();
               // r.putBeeper();
               r.turnLeft();
               r.move();
               r.putBeeper();
           }
       }
   
  
   public static void thirdMethod(Robot robot){
       makeLine(robot, 5);
       turnRight(robot);
       makeLine(robot, 2);
       makePeak(robot,2);
       makeLine(robot, 2);
   }

   public static void checkIfHome(Robot robot, int homeAvenue, int homeStreet){
       if(homeAvenue != robot.avenue() && homeStreet != robot.street()){
           robot.turnOff();
       }
   }
  
   public static void goHome(Robot robot, int homeAvenue, int homeStreet){
        robot.turnLeft();
        for (int i = 0; i<15; i++){
            robot.move();
        }
        robot.turnLeft();
        robot.move();
        robot.turnLeft();

        while (homeAvenue != robot.avenue() && homeStreet != robot.street()){
            for (int i = 0; i<15; i++){
                robot.move();
                checkIfHome(robot, homeStreet, homeStreet);
            }
            turnRight(robot);
            robot.move();
            checkIfHome(robot, homeStreet, homeStreet);
            turnRight(robot);
            for (int i = 0; i<15; i++){
                robot.move();
                checkIfHome(robot, homeStreet, homeStreet);
            }
        }
    }
      
  


   private static boolean frontIsClear() {
    return false;
}


public static void main(String args[]){
       int count=0;
       Robot robot=new Robot(10, 5, North, 1000000);
       World.setVisible(true);
       World.setDelay(5);
       World.setSize(20, 20);
      
       int homeAvenue = 10;
       int homeStreet = 5;
       
       climbStairs(robot);
       goHome(robot, homeAvenue, homeAvenue);
       //makePeak(robot,8);
       //thirdMethod(robot);


   }
}
