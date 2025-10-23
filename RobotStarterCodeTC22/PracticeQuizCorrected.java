import kareltherobot.Directions;

public class PracticeQuizCorrected implements Directions{

    public static void turnRight(Robot r){
        for(int i = 0; i < 3; i++){
            r.turnLeft();
        }
    
        //create makeHill() here{
        public static void makeHill(Robot r){

        r.turnRight();
        r.putBeeper();

        for (int i = 0; i < 2; i++){
            r.move();
            r.putBeeper();
        }

        r.turnLeft();
        r.move();
        r.turnRight();
        r.putBeeper();

        for (int i = 0; i < 2; i++){
            r.move();
            r.putBeeper();
        }

        r.turnRight();
        r.move();
        r.turnLeft();
        r.putBeeper();
        
        for (int i = 0; i < 2; i++){
            r.move();
            r.putBeeper();
        }

    }

    public static void main(String[] args){ 

        Robot cindy = new Robot(5,5,North,11);
        World.setVisible(true);
    }


}
