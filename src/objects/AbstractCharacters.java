package objects;

import java.util.Set;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class AbstractCharacters extends AbstractObjects{

	 int vida = askVida();
	 int damage = askDano();
	 //final boolean IsFriend;
	 public abstract int askVida();
	 public abstract int askDano();
	 
	public AbstractCharacters(int x, int y) {
		super(x, y);
	}

	public abstract boolean isFriend();
	
	public int getVida() {
		return vida;
	}
//	public boolean manelIsDead()
//	{
//		{
//			if(vida <= 0) {
//			vida = 0;
//			ImageGUI.getInstance().setStatusMessage("JumpMan's life is 0");
//				return true;
//			}	
//			return false;
//			}
//	}
	public void damageTaken(int damage) {
		vida -= damage;
	}
//	public boolean isDamaging(Point2D enemie) 
//	{
//		return (position.equals(enemie));
//			
//	}
	
	public int DamageGiven()
	{
		return damage;
	}
	
	private static boolean checkWalls(Point2D nextPos)
	{
		for(AbstractObjects w:Room.getGameObjects())
			if(w instanceof Wall)
			if(w.getPosition().equals(nextPos))
				return false;
		return true;
	}
	
	public abstract boolean extraConditions(Direction d);
	
	public abstract void react(AbstractCharacters enemie);
	
	public void die(AbstractCharacters character) {
		if (character.getVida() <= 0) {
			Room.die(character); //gameObjects.remove(character);
			ImageGUI.getInstance().removeImage(character);
		}
	}
	
//	public void dieMovement(AbstractMovement character) {
//		//if (character.getVida() <= 0) {
//			Room.die(character); //gameObjects.remove(character);
//			ImageGUI.getInstance().removeImage(character);
//		}
	private boolean checkUp(Direction d, Point2D nextPos,  Set<AbstractObjects> gameObjects)
	{
		if(!d.equals(Direction.UP))
			return true;
			for (AbstractObjects otherCharacter : gameObjects) {
				if(otherCharacter instanceof Stairs && (otherCharacter.getPosition().equals(nextPos) || otherCharacter.getPosition().equals(position) ))
					return true;
			}
		return false;
	}
	public Point2D move(Direction d, Set<AbstractObjects> gameObjects, Manel manel)
	{
		
			//react();
			Point2D nextPos = position.plus(d.asVector());

			if(!checkUp(d, nextPos, gameObjects))
				return position;
			if(nextPos.getX() < 0 || nextPos.getY() < 0 || nextPos.getX() >= 10 || nextPos.getY() >= 10 )                
				return null;
			//if(this instanceof Manel)
				if (!checkWalls(nextPos))
					return null;
				if(extraConditions(d) == false)
					return null;
			
				
				for (AbstractObjects otherCharacter : gameObjects) {
					if (otherCharacter instanceof AbstractCharacters)
						if ((!otherCharacter.equals(this) && otherCharacter.getPosition().equals(nextPos))) {
							if( (isFriend() && !((AbstractCharacters) otherCharacter).isFriend()) ||  (!isFriend() && ((AbstractCharacters) otherCharacter).isFriend()))
							{
								// Resolver o conflito
							//this.move(d.opposite()); // Recuar
							
							//((AbstractCharacters) otherCharacter).damageTaken(character.DamageGiven()); // Dano ao outro
							
							react( (AbstractCharacters) otherCharacter);
//							((AbstractCharacters) otherCharacter).damageTaken( this.DamageGiven());
							die((AbstractCharacters) otherCharacter);
							// Dano ao personagem que se moveu
							//System.out.println("Conflito entre " + this.getName() + " e " + otherCharacter.getName());
							}
							
							return position;
							
						}
						
						if(otherCharacter instanceof AbstractMovement)	
						{
							if ( otherCharacter.getPosition().equals(nextPos))
							//if(this.isFriend() != ((AbstractMovement) otherCharacter).isFriend())
							{
							damageTaken( ((AbstractMovement) otherCharacter).getDano()) ;
							System.out.println(vida);
							//dieMovement( (AbstractMovement) otherCharacter);
							otherCharacter.position = new Point2D(10,10);
							position=nextPos;
							return position;
							}
						}
						
						if(otherCharacter instanceof ApanharItem)
							if ((!otherCharacter.equals(this) && otherCharacter.getPosition().equals(nextPos)) && !this.isFriend())
							return position;
						//return null; // Parar a execução aqui
						}
				if((!manel.equals(this) && manel.getPosition().equals(nextPos)))
					if( (isFriend() && !manel.isFriend()) ||  (!isFriend() && manel.isFriend()))
					{
						react( manel);
//				((AbstractCharacters) otherCharacter).damageTaken( this.DamageGiven());
				die(manel);
				return position;
					}
				
				
				return position = nextPos;	
			
				}



}
