package objects;

import pt.iscte.poo.gui.ImageGUI;

public class BadMeat extends AbstractObjects implements ApanharItem {

	public BadMeat(int x,int y)
	{
		super(x,y);
	}

	public String getName() {
		return "BadMeat";
	}

	public int getLayer() {
		return 1;
	}

//	public void change()
//	{
//		
//	}
	
	@Override
	public void changeLifeManel(AbstractCharacters manel) {
		manel.damageTaken(50);
		ImageGUI.getInstance().setStatusMessage("JumpMan caught the Meat, his life decreased by 50 :(");
	}

}
