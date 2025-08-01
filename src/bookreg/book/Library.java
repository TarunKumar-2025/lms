package bookreg.book;

import java.util.Scanner;

public class Library {

	public static void main(String[] args) {
		Bookregistration lib=new Bookregistration();
		
		Scanner sc=new Scanner(System.in);
		while(true){
			System.out.println("\n 1.Add Book");
			System.out.println("\n 2.Remove Book");
			System.out.println("\n 3.Search Book");
			System.out.println("\n 4.Display Book");
			System.out.println("\n 5.Exit Book");
			int ch=sc.nextInt();
			switch(ch) {
			case 1:{
				lib.addBook();
				break;
			}
			case 2:
			{
				System.out.println("Enter isbn number");
				String b=sc.nextLine();
				lib.removebook(b);
				break;
				
			}
			case 3:
			{
				System.out.println("Enter the isbn");
				String isbn=sc.next();
				Books b=lib.search(isbn);
				if(b!=null) {
					System.out.println(b.getBkIbn()+b.getAuthor()+b.getTitle());
				}
				else {
					System.out.println("Not found");
				}
				break;
			}
			case 4:
			{
				lib.printall();
				break;
			}
			case 5:
			{
				System.exit(0);
				break;
			}
			default:
				throw new IllegalAccessError("Unexpected input");
			
			}
			
		}

	}

}
