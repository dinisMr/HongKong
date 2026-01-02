package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Monkey extends AbstractCharacters implements GenerateMovements{

	private static Direction direcao = Direction.RIGHT;
	
	public Monkey(int x,int y){
		super(x,y);
	}
	
	public String getName() {
		if(direcao == Direction.RIGHT)
		return "macacoKardFinalRight";
		return "macacoKardFinal";
	}

	public int getLayer() {
		return 2;
	}

	@Override
	public void react(AbstractCharacters character) {
		ImageGUI.getInstance().setStatusMessage("macaco atacou " + character.getClass().getName() + " dando " + damage + " de dano!");
		character.damageTaken(damage);
		System.out.println( character.vida);
	}

	public void setDirection(Direction d)
	{
		direcao = d;
	}
	
	@Override
	public boolean extraConditions(Direction d) {
		if(d.equals(Direction.DOWN) || d.equals(Direction.UP))
			return false;
		setDirection(d);
		return true;
	}
	
	public AbstractMovement generate()
	{
		return new Banana(position.getX(),position.getY() + 1);
	}

	@Override
	public boolean isFriend() {
		return false;
	}

	@Override
	public int askVida() {
		return 100;
	}

	@Override
	public int askDano() {
		return 25;
	}

//	public void move(Direction d) {
//		Point2D nextPos = position.plus(d.asVector());
//		
//		if(nextPos.getX() <= 0 || nextPos.getX() >= 10)                
//			return;
//		position = nextPos;	
//	}
	
}
