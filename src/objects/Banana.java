package objects;

import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;

public class Banana extends AbstractMovement implements ApanharItem{

	public Banana(int x,int y)
	{
		super(x,y);
	}

	public String getName() {
		return "Banana";
	}

	public int getLayer() {
		return 10;
	}

	public Direction direcaoMovement()
	{
		return Direction.DOWN;
	}
	
	@Override
	public void changeLifeManel(AbstractCharacters manel) {
		manel.damageTaken(10);
		ImageGUI.getInstance().setStatusMessage("JumpMan was caught by a banana, his life decreased by 10 :(");
		
	}

	@Override
	public boolean isFriend() {
		return false;
	}

	@Override
	public int askDano() {
		return 25;
	}

}
