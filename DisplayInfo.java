package javaPack;

public class DisplayInfo {
	
	private String grd;
	
	public DisplayInfo(String whatlevel)
	{
		this.grd = whatlevel;
		Display();
	}
	
	public void Display()
	{
		System.out.print("Your are a " + grd);
	}

}
