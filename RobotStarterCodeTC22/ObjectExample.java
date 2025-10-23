import kareltherobot.*;
public class ObjectExample implements Directions {
    
    Robot zygote;

    //make the world
    public void makeWorld(){
        zygote = new Robot(1, 4, North, 30);
        World.setVisible(true);
    }



    //move the robot
    public void moveRobot(){
        zygote.move();
        zygote.move();
        

    }


    public static void main(String[] args){

        ObjectExample temp = new ObjectExample();
        temp.makeWorld();
        temp.moveRobot();




    }


}
