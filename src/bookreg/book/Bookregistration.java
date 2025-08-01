package bookreg.book;

import java.util.HashMap;
import java.util.Scanner;

public class Bookregistration {
	private HashMap<String, Books> bk=new HashMap<String, Books>();
	void addBook()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Isbn");
		String bkIsbn=sc.next();
		System.out.println("Enter the author");
		String author=sc.next();
		System.out.println("Enter the title");
		String title=sc.next();
		System.out.println("Enter the year");
		String yearpub=sc.next();
		Books b=new Books(bkIsbn,author,title,yearpub);
		if(!bk.containsKey(bkIsbn))
		{
			bk.put(bkIsbn,b);
		}
		else
		{
			System.out.println("already existed");
		}
				
	}
void removebook(String bkIsbn)
{
	if(bk.containsKey(bkIsbn))
	{
		bk.remove(bkIsbn);
		System.out.println("Book is removed");
	}
	else
	{
		System.out.println("no book found");
	}
}
Books search(String bkIsbn) {
	return bk.get(bkIsbn);
}
void printall()
{

	System.out.println(this.bk);
}
	
}

