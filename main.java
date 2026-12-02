
public class main {

	public static void main(String[] args){
			
			 book book1 = new book();
			 book1.setTitle( " Clean Code " ) ;
			 book1.setAuthor( " Robert C . Martin " ) ;
			 book1.setPrice (3200.0) ;
			
			
			 // book1.price = -500.0;  before encapsulation
			 book book2 = new book () ;
			 book2.setTitle ( " Effective Java " ) ;
			 book2.setAuthor ( " Joshua Bloch " ) ;
			 book2.setPrice (4500.0) ;
			 
             book book3 = new book();
             book3.setTitle ( " Thinking, Fast and Slow " ) ;
			 book3.setAuthor ( " Kahneman, Daniel " ) ;
			 book3.setYear(2011);
			 book3.setPrice (4000.0) ;
			 
			 System.out.println ( " === Book 1 === " ) ;
			 // assuming that i entered a wrong book1 price ;so i edited it using setter below:
			 book1.setPrice(3200.0);
			 book1.displayInfo () ;
			 System.out.println( " === Book 2 === " ) ;
			 book2.displayInfo () ;
			 System.out.println( " === Book 3 === " ) ;
			 book3.displayInfo () ;
			 System.out.println( " Book 1 price is : " + book1.getPrice () + " DA" );
		     // book1.price = -5.0; compilation error : The field book.price is not visible
			 book1.setPrice (2900.0) ;
			 System.out.println ( " === Book 1 after price update === " ) ;
			 book1.displayInfo();
			 /* book1.title = "hacked";
			 compilation error = The field book.title is not visible
			 * explaining why this error is a feature, not a bug :
			 * its because of encapsulation property in OPP ; that provide a secure access to objects's attributes
			 * so that no other person neither a class can acess other classes directly 
			 * that preserve main data from corruption
  */
			 book2.setPrice(3999.0);
			 book2.displayInfo();
			
			 System.out.println ( " My favorite book :> : " ) ;
			 System.out.println ( " Title -> " + book3 . getTitle () ) ;
			 System.out.println ( " Author -> " + book3 . getAuthor () ) ;
			 System.out.println ( " Price -> " + book3 . getPrice () + " DA " ) ;
			 System.out.println ( " Year -> " + book3 . getYear () ) ;
	         
			 
}
		
}
