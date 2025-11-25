package task5;

public class Records {
	static String universityName;
	String name;
	String department;
	
	Records(String name1, String department1 ){
		name=name1;
		department=department1;
	}
	 void showDetails() {
		   System.out.println("University Name : " +universityName );
	        System.out.println(" Faculty Name : " + name);
	        System.out.println("Department : " + department);
	        System.out.println("-------------------------");
	    }

	   public static void main(String[] args) {
		   Records . universityName = "Stanford University";
	        
	        
		   Records  obj1 = new Records("Dr.Robert Brown ", "Computer science");
		   Records obj2 = new Records("Dr.Lisa Green", "Physics");
	        
	        
	        obj1.showDetails();
	        obj2.showDetails();
	    
	   }   
	
	

}
