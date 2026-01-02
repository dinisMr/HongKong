package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public class Floor extends AbstractObjects {

	public Floor(int x,int y)
	{
		super(x,y);
	}

	public String getName() {
		return "Floor";
	}

	public int getLayer() {
		return 0;
	}
}
