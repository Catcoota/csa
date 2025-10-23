import kareltherobot.*;
public class StaticExample implements Directions {
    
    public static void main(String[] args){

        Robot nessy = new Robot(8, 8, North, 10);
        World.setVisible(true);
        World.setDelay(20);
        nessy.putBeeper();
        nessy.move();
        nessy.move();
        nessy.putBeeper();

        turnRight(nessy);
        nessy.move();
        nessy.move();

        for(int i = 0; i < 3; i++){
            nessy.turnLeft();
        }



    }

    public static void turnRight(Robot nes){
        System.out.println("Got to turRight");
        for(int i = 0; i < 3; i++){
            nes.turnLeft();
        }
    }



}
