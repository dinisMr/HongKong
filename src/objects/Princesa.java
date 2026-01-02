package objects;

public class Princesa extends AbstractObjects implements ApanharItem{

	public Princesa(int x, int y) {
		super(x, y);
	}

	@Override
	public String getName() {
		return "Princess" ;
	}

	@Override
	public int getLayer() {
		return 2;
	}

	@Override
	public void changeLifeManel(AbstractCharacters manel) {
		System.exit(0);
	}

}
