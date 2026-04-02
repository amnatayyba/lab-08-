public class SmartCamera extends SmartDevice{
    private boolean recording;

public SmartCamera(String brand,int battery,boolean recording){
   super(brand,battery);
   this.recording=recording;
}
  public boolean isRecording(){
   return recording;
}
public void setRecording(boolean recording){
   this.recording=recording;
}
public void performFunction(){
    System.out.println("Recording Video...");
}
public void powerConsumption(){
   if (battery>0){
     battery-=10;
  }
}
public String toString(){
   return "SmartCamera|Brand:" +brand  +"|Battery:"  +battery + "%Recording:" +recording;
 }
} 