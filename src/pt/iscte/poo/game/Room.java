package pt.iscte.poo.game;
import objects.Princesa;

//23
import java.io.File;
import java.io.FileNotFoundException;
import java.security.PublicKey;
import java.sql.Time;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.Timer;
import java.util.TreeSet;

import objects.AbstractCharacters;
import objects.AbstractMovement;
import objects.AbstractObjects;
import objects.ApanharItem;
import objects.BadMeat;
import objects.Banana;
import objects.Bat;
import objects.Door;
import objects.Floor;
import objects.GenerateMovements;
import objects.Manel;
import objects.GoodMeat;
import objects.Monkey;
import objects.Stairs;
import objects.Sword;
import objects.Trap;
import objects.Wall;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Room {
	String nomeFicheiro;
	static Manel manel;
	static Set<AbstractObjects> gameObjects = new HashSet<AbstractObjects>();
	static Set<AbstractMovement> movebles= new HashSet<AbstractMovement>();

	public Room(File file) {
		nomeFicheiro = file.getName();

		for (int i = 0; i != 10; i++)
			for (int j = 0; j != 10; j++)
				ImageGUI.getInstance().addImage(new Floor(i, j));
		try {
			Scanner scanner = new Scanner(file);
			scanner.nextLine();
			int j = 0;
			while (scanner.hasNextLine()) {
				String frase = scanner.nextLine();
				for (int i = 0; i != frase.length(); i++) {
					char c = frase.charAt(i);
					AbstractObjects obj = create(c, new Point2D(i, j));
					ImageGUI.getInstance().addImage(obj);
				}
				j++;
			}
			scanner.close();
		} catch (FileNotFoundException e) {
			System.out.println("ficheiro nao encontrado indique o nome do ficheiro ");
			Scanner novoFile = new Scanner(System.in);
			String nomeFicheiro = novoFile.nextLine();
			novoRoom(new File(nomeFicheiro));
			novoFile.close();
			System.err.println("file not found");
		}
	}
	 static Room novoRoom(File file)
	{
		return new Room(file);
	}

	public AbstractObjects create(char nome, Point2D posicao) {
		switch (nome) {
		case ('H'):
			return manel = new Manel(posicao.getX(), posicao.getY());

		case ('B'):
			Bat bat = new Bat(posicao.getX(), posicao.getY());
			gameObjects.add(bat);
			return bat;
			
		case ('G'):
			Monkey monkey = new Monkey(posicao.getX(), posicao.getY());
			gameObjects.add(monkey);
			return monkey;

		case ('0'):
			Door door = new Door(posicao.getX(), posicao.getY());
			gameObjects.add(door);
			return door;
			
		case ('P'):
			Princesa princesa= new Princesa(posicao.getX(), posicao.getY());
			gameObjects.add(princesa);
			return princesa;

		case ('s'):
			Sword sword = new Sword(posicao.getX(), posicao.getY());
			gameObjects.add(sword);
			return sword;

		case ('m'):
			GoodMeat meat = new GoodMeat(posicao.getX(), posicao.getY());
			gameObjects.add(meat);
			return meat;

		case ('t'):
			Trap trap = new Trap(posicao.getX(), posicao.getY());
			gameObjects.add(trap);
			return trap;

		case ('W'):
			Wall wall = new Wall(posicao.getX(), posicao.getY());
			gameObjects.add(wall);
			return wall;

		case ('S'):
			Stairs stairs = new Stairs(posicao.getX(), posicao.getY());
			gameObjects.add(stairs);
			return stairs;

//		case ('b'):
//			Bomb bomb = new Bomb(posicao.getX(), posicao.getY());
//			gameObjects.add(bomb);
//			return bomb;
		}
		return new Floor(posicao.getX(), posicao.getY());
	}

	public boolean getItem() {

		for (AbstractObjects obj : gameObjects)
			if (obj.getPosition().equals(manel.getPosition()))
				if (obj instanceof ApanharItem) {

					((ApanharItem) obj).changeLifeManel(manel);

					ImageGUI.getInstance().removeImage(obj);
					return gameObjects.remove(obj);

				}
		return false;
		// gameObjects.forEach(t -> Sword);
	}

//	public void changeItemAfterTime(Class<? extends AbstractObjects> type) {
//		for (AbstractObjects obj : gameObjects)
//			if (type.isInstance(obj))
//				if (obj.getPosition().equals(manel.getPosition()))
//				// if(obj instanceof type)
//				{
//					ImageGUI.getInstance().removeImage(obj);
//					gameObjects.remove(obj);
//
//					AbstractObjects newObj = ((AlterarObjeto) obj).changeItem();
//					System.out.println(newObj.getName());
//					gameObjects.add(newObj);
//					ImageGUI.getInstance().addImage(newObj);
//				}
//	}

//	public void removeSword() {
//		ImageGUI.getInstance().removeImage(sword);
//	}

	public void moveDownNoFloor() {
		for (AbstractObjects s : gameObjects) {
			if (s instanceof Stairs || s instanceof Wall)
				if (s.getPosition().getNeighbourhoodPoints().get(1).equals(manel.getPosition())) // 3 para down

					return;
			if (s instanceof Stairs)
				if (s.getPosition().equals(manel.getPosition()))
					return;

		}
		sleep();
		getItem();
		manel.move(Direction.DOWN,gameObjects,manel);
		getItem();
	}

	public void sleep() {
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static Set<AbstractObjects> getGameObjects() {
		return gameObjects;
	}


	

	public void move(Direction d, Class<?> objectType)
	{
		for(AbstractObjects obj : gameObjects)
		{
			if(objectType.isInstance(obj))
				if(obj instanceof AbstractCharacters)
					((AbstractCharacters) obj).move(d, gameObjects,manel);
	}
		if(objectType.isInstance(manel))
			 manel.move(d,gameObjects,manel);
		movebles.removeIf(c -> c.getPosition().getY() == 10 || c.getPosition().getX() == 10 || c.getPosition().getY() == -1 || c.getPosition().getX() == -1);
					//handleMovement((Move) obj, d);
	}
	public void moveMoveble(Class<?> objectType)
	{
	for(AbstractMovement obj : movebles)
	{
			if( objectType.isInstance(obj))
				obj.move(gameObjects,manel);
	}	
		movebles.removeIf(c -> c.getPosition().getY() == 10 || c.getPosition().getX() == 10 || c.getPosition().getY() == -1 || c.getPosition().getX() == -1);
			//if(obj.getPosition() )
	}
	public static void die(AbstractObjects character) {
//		if (character.getVida() <= 0) {
//			gameObjects.remove(character);
//			ImageGUI.getInstance().removeImage(character);
//		}
		//character.die(character);
		gameObjects.remove(character);
	}


	public void generateMoveble(Class<?> objectType) {
		for (AbstractObjects obj : gameObjects)
			if (objectType.isInstance(obj)) {
				//AbstractMovement b = new objectType(obj.getPosition().getX(), monkey.getPosition().getY() + 1);
				AbstractMovement result =((GenerateMovements) obj).generate();
				movebles.add(result);
				ImageGUI.getInstance().addImage(result);
			}
	}

//	public void moveBananas() {
//	//	System.out.println(bananas.size());
//		for (AbstractMovement) {
//			b.move(Direction.DOWN);
//			if (b.getPosition().getY() == 9)
//				ImageGUI.getInstance().removeImage(b);
//		}
//	}

//	public void removeBananas() {
//		movebles.removeIf(c -> c.getPosition().getY() == 9);
//	}

	public boolean manelIsDead() {
		return manel.manelIsDead();

	}


	public static boolean hasObjectOfType(Point2D p, Class<?> objectType) {

		for (AbstractObjects obj : gameObjects) {
			if (objectType.isInstance(obj) && obj.getPosition().equals(p)) {
				return true;
			}
		}
		return false;
	}


	public void nextLevel() {
		// String result;
		// if(nomeFicheiro == "room0.txt")
		// result= new String( "room1.txt");
		// else
		// result = new String("room2.txt");
		ImageGUI.getInstance().clearImages();
		// enemies.clear();
		gameObjects.clear();
		movebles.clear();
		manel = null;
	}

}