package task5;

public class Mobile {
	static String storeName;
      String brand;
	 double price;
	 
	 Mobile(String brand1, double price1){
	     brand =brand1;
		 price = price1;
	 }
	   void showDetails() {
		   System.out.println("storeName : " + storeName);
	        System.out.println(" Mobile brand : " + brand);
	        System.out.println("Mobile price: " + price);
	        System.out.println("-------------------------");
	    }

	   public static void main(String[] args) {
		   Mobile .storeName = "Tech World";
	        
	        
	        Mobile mobile1 = new Mobile("Apple ", 1200);
	        Mobile mobile2 = new Mobile("Samsung", 900);
	        
	        
	        mobile1.showDetails();
	        mobile2.showDetails();
	    
	   }   
	
}













	
	    
	


	


