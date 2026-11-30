package srushtibvehicle;
 public abstract class vehicle {
protected String brand;
protected String model;
protected String year;
//constructor
public vehicle(String brand,String model,String year) {
this.brand=brand;
this.model=model;
this.year=year;
}
//Abstract method declaration
public abstract void displaydetails();
}
