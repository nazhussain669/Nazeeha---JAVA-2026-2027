package javaPack;

import java.util.Scanner;

public class CollectInfo 
{
	Scanner allinput = new Scanner(System.in);
	public CollectInfo()
	{
		System.out.print("Which grade level, enter 9, 10, 11, 12: ");
		int whichgrade = allinput.nextInt();
		
		DetermineGrade(whichgrade);
	}
	
	public void DetermineGrade(int grdlevel)
	{
		String level = "";
		switch(grdlevel)
		{
		case 9:
			level = "Freshman";
			break;
		case 10:
			level = "Sophomore";
			break;
		case 11:
			level = "Junior";
			break;
		case 12:
			level = "Senior";
			break;
		default:
			level = "N/A";
			break;
		}
		
		DisplayInfo dispinfo = new DisplayInfo(level);
	}
}
