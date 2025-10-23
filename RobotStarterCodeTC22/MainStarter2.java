import javax.swing.*;
import java.awt.event.*;
import kareltherobot.*;

public class MainStarter2 implements Directions
{
  public static void main(String[] args) 
	{

		//My robot's name is bobbie
        Robot bobbie = new Robot(6,4,North,50);
		
		World.setVisible(true);
		World.setSize(7, 9);
		World.setDelay(20);

		//Letter S
		bobbie.putBeeper();
		bobbie.move();
		bobbie.turnLeft();
		bobbie.move();

		for(int i=0;i<2;i++){
			bobbie.putBeeper();
			bobbie.move();
		}

		bobbie.turnLeft();
		bobbie.move();

		for(int i=0;i<2;i=i+1){
			bobbie.putBeeper();
			bobbie.move();
		}

		bobbie.turnLeft();
		bobbie.move();

		for(int i=0;i<2;i=i+1){
			bobbie.putBeeper();
			bobbie.move();
		}
		
		for(int i=0;i<3;i=i+1){
			bobbie.turnLeft();
		}

		bobbie.move();

		for(int i=0;i<2;i=i+1){
			bobbie.putBeeper();
			bobbie.move();
		}

		for(int i=0;i<3;i=i+1){
			bobbie.turnLeft();
		}

		bobbie.move();

		for(int i=0;i<2;i=i+1){
			bobbie.putBeeper();
			bobbie.move();
		}

		for(int i=0;i<3;i=i+1){
			bobbie.turnLeft();
		}

		bobbie.move();
		bobbie.putBeeper();


		//Move to begin K
		for(int i=0;i<3;i=i+1){
			bobbie.turnLeft();
		}

		for(int i=0;i<5;i=i+1){
			bobbie.move();
		}

		bobbie.turnLeft();

		for(int i=0;i<5;i=i+1){
			bobbie.move();
		}
		

		//Letter K
		bobbie.putBeeper();
		bobbie.turnLeft();
		bobbie.turnLeft();

		for(int i=0;i<6;i++){
			bobbie.move();
			bobbie.putBeeper();
		}

		bobbie.turnLeft();
		bobbie.move();
		bobbie.turnLeft();

		for(int i=0;i<2;i=i+1){
			bobbie.move();
			bobbie.move();
			bobbie.putBeeper();
		}

		bobbie.move();

		for(int i=0;i<3;i=i+1){
			bobbie.turnLeft();
		}

		bobbie.move();
		bobbie.putBeeper();
		
		for(int i=0;i<3;i=i+1){
			bobbie.turnLeft();
		}

		for(int i=0;i<4;i=i+1){
			bobbie.move();
		}

		bobbie.putBeeper();
		bobbie.move();
		bobbie.turnLeft();
		bobbie.move();
		bobbie.putBeeper();
		bobbie.turnLeft();

		for(int i=0;i<6;i=i+1){
			bobbie.move();
		}

		bobbie.putBeeper();
	}
}