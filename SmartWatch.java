class SmartWatch extends SmartDevice{
  private int stepCount;

public SmartWatch(String brand,int battery,int stepCount){
   super(brand,battery);
   this.stepCount=stepCount;
}
public int getStepCount(){
   return stepCount;
}
public void setStepCount(int stepCount){
    this.stepCount=stepCount;
}

public void performFunction(){
  System.out.println("Tracking steps....");
}

public void powerConsumption(){
  if(battery>0){
      battery-=5;
  }
}
public String toString(){
   return "SmartWatch|Brand:" +brand  +"|Battery:" +battery+  "%|Steps:" +stepCount;
  }
}