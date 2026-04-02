abstract class SmartDevice{
   protected String brand;
   protected int battery;

public SmartDevice(String brand,int battery){
    this.brand=brand;
    this.battery=battery;
}
//abstract methods
public abstract void performFunction();
public abstract void powerConsumption();

//concrete methods
public void chargeBattery(int amount){
   this.battery+=amount;
   System.out.println("battery charged!");
}
public void displayBrand(){
    System.out.println("Brand:" +brand);
}
public final void deviceType(){
   System.out.println("This is a smart device");
  }
}
