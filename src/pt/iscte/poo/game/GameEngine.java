package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;

import objects.AbstractObjects;
import objects.Banana;
import objects.Bat;
import objects.Door;
import objects.GoodMeat;
import objects.Manel;
import objects.Monkey;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;

public class GameEngine implements Observer {
	//int nivel = 0;
	public static int countLevel = 0;
	//public boolean jump;
	private static Room currentRoom;
	private int lastTickProcessed = 0;
	
	public GameEngine(File file) {
		currentRoom= new Room(file);
		ImageGUI.getInstance().update();
	}

	@Override
	public void update(Observed source) {
		int tik = 0;
		if (ImageGUI.getInstance().wasKeyPressed()) {
			int k = ImageGUI.getInstance().keyPressed();
			System.out.println("Keypressed " + k);
			if(Direction.isJump(k))
			{
				k = KeyEvent.VK_RIGHT;
				currentRoom.move(Direction.directionFor(k), Manel.class);
				//(Direction.directionFor(k));
			}
			if (Direction.isDirection(k) || Direction.isJump(k)) {
				System.out.println("Direction! ");
				currentRoom.move(Direction.directionFor(k), Manel.class);
				reset();
				//nextLevel();
				//currentRoom.getItem();
					//currentRoom.removeSword();
					//ImageGUI.getInstance().setStatusMessage("JumpMan caught the sward! Damage lever has increased by 15");
				currentRoom.getItem();
				 tik = lastTickProcessed + 1;
			}
		}
			if(tik < lastTickProcessed )
				for(int i=0;i!=2;i++)
				{
					ImageGUI.getInstance().update();
					currentRoom.moveDownNoFloor(); 
				}
				         
			
		
		int t = ImageGUI.getInstance().getTicks();
		while (lastTickProcessed < t) {
			
			processTick();
		}
		if(lastTickProcessed % 3 == 0)
			currentRoom.generateMoveble(Monkey.class);
		
				
		ImageGUI.getInstance().update();
		
		ImageGUI.getInstance().update();
		
	}

	private void processTick() {
		OpenDoor();
		currentRoom.move(Direction.random(),Monkey.class);
		currentRoom.move(Direction.random(), Bat.class);
		//currentRoom.getItem();
		
//		if(lastTickProcessed == 10)
//			currentRoom.changeItemAfterTime(GoodMeat.class );

		currentRoom.moveMoveble(Banana.class);
		//currentRoom.removeBananas();
		
		System.out.println("Tic Tac : " + lastTickProcessed);
		lastTickProcessed++;
	}

	public void reset()
	{
		
		if(currentRoom.manelIsDead()) {
			currentRoom.nextLevel();
		ImageGUI.getInstance().clearImages();
		currentRoom= new Room(new File("room0.txt"));
		ImageGUI.getInstance().update();
		}
	}

	public static void loadNextRoom(File nextRoomFile) {	  
	    //ImageGUI.getInstance().clearImages(); 
	    //Room.gameObjects.clear(); 
	    //Room.m= null; 	    
	   if(Room.hasObjectOfType(Room.manel.getPosition(), Door.class) )
	   {
		//OpenDoor();
		currentRoom.nextLevel();
		currentRoom = new Room(nextRoomFile);	    
	    ImageGUI.getInstance().update();
	   }
	   }
	
	
	public static void OpenDoor()
	{
		if (Room.hasObjectOfType(Room.manel.getPosition(), Door.class)) { 
			Door.setOpen();
			ImageGUI.getInstance().setStatusMessage("Manel went through the door");
			//delayedMessage(3);
			countLevel++;
			GameEngine.loadNextRoom(new File("room" + countLevel + ".txt"));
		} else 
			Door.setClosed();
		
	}
//	public void nextLevel()
//	{
//		if(currentRoom.checkLevels())
//		currentRoom = currentRoom.nextLevel();
//	}

}
