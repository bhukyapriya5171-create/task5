package task5;

 class Book {
   static  String libraryName;
	String  title;
	 String author;
	
	Book(String title1, String author1){
	 title = title1;  
	  author= author1;
	}
 
	public  void displayinfo() {
		 System.out.println("Library Name:"  + libraryName);
	        System.out.println("Book Title:" + title);
	        System.out.println("BooK Author: " + author);
	        System.out.println("-------------------------");
	 }
 



       public static void main(String[] args) {
		Book.libraryName = "City Public Library";
		Book book1 = new Book("The Great Gatsby", "F.ScottFitzgerald");
		Book book2 = new Book("1984", "George Orwell");
		
     
		book1.displayinfo();
		book2.displayinfo();
	}

	 }
