package task5;

public class Hospital {
static String  Name1;
String Name;
int Age;

Hospital(String Name1, int Age1){
   Name =Name1;
	 Age = Age1;
}
 void showDetails() {
	   System.out.println("Hospital Name : " + Name1 );
      System.out.println(" patient Name : " + Name);
      System.out.println("patient  Age: " + Age);
      System.out.println("-------------------------");
 }

     public static void main(String[] args) {
	  Hospital. Name1 = "city care Hosptial";
      
      
      Hospital obj1 = new Hospital("John ", 45);
      Hospital obj2 = new Hospital("Emma Watsion", 30);
      
      
      obj1.showDetails();
      obj2.showDetails();
  
 }   

















}
