
import javax.swing.*;
import java.awt.event.*;
import kareltherobot.*;

//This poor robot is broken! Work with your partner to fix his problems. Comment where you have made a change to the code and what the issue was. 

//Note: there are two pop culture references made in this code: a Saturday Morning Cartoon and a Movie. Bonus: list those references here: 

//mistake #3: in the line below, "Main" should be replaced with "BrokenRobot"
public class BrokenRobot implements Directions{
    public static void main(String[] args) {
        //mistake #12: changed 12,12 to 9,3
        Robot fred = new Robot(9,3,East,9);
        World.setVisible(true);
            World.setSize(15, 15);
            World.setDelay(5);

            //mistake #1: the line below is missing ";"
            for(int i=0; i<5; i++)
            {
                fred.move();
                fred.putBeeper();
                //mistake #4: in the line above, there is a ";" missing after the ()
            }

            makeVertical(fred);

            turnRight(fred);

            for(int i=0; i<4; i++)
            {
                //mistake #2: typo in the line below. it says "fres" instead of "fred"
                fred.move();
                fred.putBeeper();}
            }   
    
        //mistake #5: in the line below there is a typo. the method name should be "makeVertical"
        //mistake #9: replaced "Robot wilma" in the () with "Robot fred"
        public static void makeVertical(Robot fred){
            fred.turnLeft();
            for (int i=0; i<4; i++)
            {
                fred.move();
                fred.putBeeper();
            }
        }

        //mistake #6: in the () I added "Robot " in front of "fred"
        public static void turnRight(Robot fred){
            //mistake #7: in the line below I changed 2 to 1
            for(int i=0; i<3; i+=1)
            {
                //mistake #8: added "fred." in front of the method below
                fred.turnLeft();
            }
        }
    }

