package srushtibvehicle;
public class Car extends vehicle {
private String color;
//constructor
public Car(String brand,String model,String year,String color) {
super(brand,model,year);
this.color=color;
}
//method overriding
public void displaydetails() {
System.out.println("Car Details:");
System.out.println("Brand:"+brand);
System.out.println("Model:"+model);
System.out.println("Year:"+year);
System.out.println("Color:"+color);
}
}
