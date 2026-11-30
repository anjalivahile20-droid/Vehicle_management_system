package srushtibvehicle;
public class Truck extends vehicle {
private int loadcapacity;
//ctor
public Truck(String brand,String model,String year,int loadcapacity) {
super(brand,model,year);
this.loadcapacity=loadcapacity;
} 
public void displaydetails()
{ 
	System.out.println("Truck Details:"); 
System.out.println("Brand:"+brand); 
System.out.println("Model:"+model);
System.out.println("Year:"+year); 
System.out.println("Load Capacity:"+loadcapacity);
} 
}
