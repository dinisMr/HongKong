package objects;

import pt.iscte.poo.utils.Point2D;

public class Stairs extends AbstractObjects {

	public Stairs(int x,int y)
	{
		super(x,y);
	}

	public String getName() {
		return "Stairs";
	}

	public int getLayer() {
		return 1;
	}

//	public Point2D positionMinus1()
//	{
//		return new Point2D(super.getPosition().getX(),super.getPosition().getY() - 1);
//	}
}

