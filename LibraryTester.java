package javaPack;

public class LibraryTester {

	public static void main(String[] args) 
	{
		Book collectBook1 = new Book("The Hunger Games", "Suzanne Collins", 384, true);
		collectBook1.displayInfo();
		
		Book collectBook2 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 180, false);
		collectBook2.displayInfo();
	}

}