package objects;

import pt.iscte.poo.utils.Point2D;

public class Wall extends AbstractObjects {

	public Wall(int x, int y) {
		super(x,y);
	}

	public String getName() {
		return "pistakartLadoFinal";
	}

	public int getLayer() {
		return 1;
	}
	
//	public Point2D positionMinus1(int x,int y)
//	{
//		return new Point2D(super.getPosition().getX() + x,super.getPosition().getY() + y);
//	}
}
