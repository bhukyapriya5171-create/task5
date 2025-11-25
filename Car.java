package task5;

public class Car {
	static String showroomName;
	String modelName;
	double price;
  Car(String modelName1, double price1){
	modelName = modelName1;
	 price =price1;
  }
  
    void displayDetails() {
    	System.out.println("Showroom Name: " + showroomName);
    	System.out.println("Car Model :"  + modelName);
    	System.out.println("Car price :" +price);
    	System.out.println("------------------");
    }
	
	 public static void main(String[] args) {
		
		 Car.showroomName = "Elite Motors";
		 
		 Car car1 = new Car("Tesla Model s", 80000);
		 Car car2 = new Car("BMW X5", 75000);
				 
		 
		 
		 car1.displayDetails();
		car2.displayDetails();
		

	}

}
