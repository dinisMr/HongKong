package objects;

import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;

public class Bat extends AbstractCharacters{

	public Bat(int x, int y) {
		super(x, y);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int askVida() {
		return 50;
	}

	@Override
	public int askDano() {
		return 25;
	}

	@Override
	public boolean isFriend() {
		return false;
	}

	@Override
	public boolean extraConditions(Direction d) {
		if(d.equals(Direction.UP))
		return false;
		return true;	
	}

	@Override
	public void react(AbstractCharacters enemie) {
		enemie.damageTaken(damage);
		ImageGUI.getInstance().setStatusMessage("morcego atacou " + enemie.getClass().getName() + " dando " + damage + " de dano!");
	}

	@Override
	public String getName() {
		return "Bat";
	}

	@Override
	public int getLayer() {
		return 2;
	}

}
