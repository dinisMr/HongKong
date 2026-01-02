package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Manel extends AbstractCharacters implements ChangeDamage{

	private static Direction direcao = Direction.RIGHT;
	
	public Manel(int x,int y){
		super(x,y);
	}
	
	public String getName() {
		if(direcao.equals( Direction.RIGHT))
		return "marioKart";
		if(direcao.equals( Direction.LEFT))
			return "marioKartLeft";
		if(direcao.equals( Direction.UP))
			return "marioKartUp";
		return "marioKartDown";
	}

	public int getLayer() {
		return 2;
	}
	
	public void setDirection(Direction d)
	{
		direcao = d;
	}

	@Override
	public void changeDamage(int nr) {
		damage += nr;
	}

	public boolean manelIsDead()
	{
		{
			if(vida <= 0) {
			vida = 0;
			ImageGUI.getInstance().setStatusMessage("JumpMan's life is 0");
				return true;
			}	
			return false;
			}
	}

	@Override
	public void react(AbstractCharacters enemie) {
		ImageGUI.getInstance().setStatusMessage("manel atacou " + enemie.getClass().getName() + " dando " + damage + " de dano!");
		enemie.damageTaken(damage);
		System.out.println(enemie.vida);
		
	}

	@Override
	public boolean extraConditions(Direction d) {
		setDirection(d);
		return true;
	}

	@Override
	public boolean isFriend() {
		return true;
	}

	@Override
	public int askVida() {
		// TODO Auto-generated method stub
		return 100;
	}

	@Override
	public int askDano() {
		return 25;
	}

	
//	private static boolean checkWalls(Point2D nextPos)
//	{
//		for(AbstractObjects w:Room.getGameObjects())
//			if(w.getName() == "Wall")
//			if(w.getPosition().equals(nextPos))
//				return false;
//		return true;
//	}
//	
//	
//	public void move(Direction d) {
//		Point2D nextPos = position.plus(d.asVector());
//		
//		if(nextPos.getX() < 0 || nextPos.getY() < 0 || nextPos.getX() >= 10 || nextPos.getY() >= 10 || !checkWalls(nextPos))                
//			return;
//		position = nextPos;	
//	}
	
}
