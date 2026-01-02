package objects;

import pt.iscte.poo.gui.ImageGUI;

public class GoodMeat extends AbstractObjects implements ApanharItem  {

	public GoodMeat(int x,int y)
	{
		super(x,y);
	}

	public String getName() {
		return "GoodMeat";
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
		manel.damageTaken(-50);
		ImageGUI.getInstance().setStatusMessage("JumpMan caught the Meat, his life increased by 50 :)");
		}

//	@Override
//	public AbstractObjects changeItem() {
//		return new BadMeat(position.getX(),position.getY());
//	}
}
