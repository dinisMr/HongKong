package objects;

public class Door extends AbstractObjects {

	private static boolean isOpen;
	
	public Door(int x,int y)
	{
		super(x,y);
	}

	public String getName() {
		if(!isOpen)
			return "DoorClosed";
		return "DoorOpen";
	}

	public int getLayer() {
		return 1;
	}

	public boolean isOpen()
	{
		return isOpen;
	}
	
	public static void setOpen()
	{
		isOpen = true;
	}
	
	public static void setClosed()
	{
		isOpen = false;
	}
	
}
