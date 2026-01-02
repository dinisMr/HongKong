package objects;

import pt.iscte.poo.gui.ImageGUI;

public class Sword extends AbstractObjects implements ApanharItem {

	public Sword(int x,int y)
	{
		super(x,y);
	}

	public String getName() {
		return "Sword";
	}

	public int getLayer() {
		return 1;
	}

	@Override
	public void changeLifeManel(AbstractCharacters manel) {
		manel.damageTaken(-20);
		ImageGUI.getInstance().setStatusMessage("JumpMan caught the sward! Damage lever has increased by 15");
	}

}
