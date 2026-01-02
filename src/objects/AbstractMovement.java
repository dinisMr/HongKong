package objects;

import java.util.Set;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class AbstractMovement extends AbstractObjects {

	int dano = askDano();
	
	public abstract boolean isFriend();
	
	public abstract int askDano();
	
	public AbstractMovement(int x,int y) {
		super(x, y);
	}

	public int getDano()
	{
		return dano;
	}
//	private static boolean checkWalls(Point2D nextPos)
//	{
//		for(AbstractObjects w:Room.getGameObjects())
//			if(w.getName() == "Wall")
//			if(w.getPosition().equals(nextPos))
//				return false;
//		return true;
//	}
	
	public abstract Direction direcaoMovement();
	
	public Point2D move(Set<AbstractObjects> gameObjects, Manel manel)
	{
		Point2D nextPos = position.plus(direcaoMovement().asVector());
		for (AbstractObjects otherCharacter : gameObjects)
				if (otherCharacter instanceof AbstractCharacters)
					if (!otherCharacter.equals(this) && otherCharacter.getPosition().equals(nextPos))
				{
						if(((AbstractCharacters) otherCharacter).isFriend() != isFriend())
						{
					((AbstractCharacters) otherCharacter).damageTaken(dano);
					position = new Point2D(10,10);
					return position;
				}
				}
			
		if ( manel.getPosition().equals(nextPos)) {
			if(manel.isFriend() != isFriend()) {
				manel.damageTaken(dano);
				System.out.println(manel.vida);
			}
			position = new Point2D(10,10);
			return position;
		}
			position = nextPos;	
	return position;	
	}
	}
