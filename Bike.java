package srushtibvehicle;
public class Bike extends vehicle{
private int wheels;
//ctor
public Bike(String brand,String model,String year,int wheels) {
super(brand,model,year);
this.wheels=wheels;
}
//method overriding
public void displaydetails() {
System.out.println("Bike Details:");
System.out.println("Brand:"+brand);
System.out.println("Model:"+model);
System.out.println("Year:"+year);
System.out.println("Number of Wheels:"+wheels);
}
}
