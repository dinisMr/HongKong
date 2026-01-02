package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class AbstractObjects implements ImageTile {

	Point2D position;
	
	public AbstractObjects(int x,int y)
	{
		position=new Point2D(x,y);
	}

	@Override
	public abstract String getName();

	@Override
	public abstract int getLayer();

	@Override
	public Point2D getPosition() {
		return position;
	}

	
//	public Point2D positionMinus1()
//	{
//		return new Point2D(position.getX(),position.getY()- 1);
//	}
}

