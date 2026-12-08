package javaPack;

public class Book {
	
	String title; //instance variables
	String author;
	int pageCount;
	boolean isCheckedOut;
	
	public Book()
	{
		
	}
	//parameterized constructor	
	public Book(String title, String author, int pageCount, boolean isCheckedOut) //give specific values
	{
		this.title = title;
		this.author = author;
		this.pageCount = pageCount;
		this.isCheckedOut = isCheckedOut;
	}
		
	public void displayInfo() //method to display object info
	{
		System.out.println("Title: " + this.title + " Author: " + this.author + " Page Count: " + this.pageCount + " Borrowed? : " + this.isCheckedOut);
	}

}