package objects;

public class Trap extends AbstractObjects implements ApanharItem {

	public Trap(int x,int y)
	{
		super(x,y);
	}

	public String getName() {
		return "Trap";
	}

	public int getLayer() {
		return 1;
	}

	@Override
	public void changeLifeManel(AbstractCharacters manel) {
		manel.damageTaken(-50);
	}

}

