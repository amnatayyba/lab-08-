public class SmartSpeaker extends SmartDevice{
   private int volume;

public SmartSpeaker(String brand,int battery,int volume){
   super(brand,battery);
   this.volume=volume;
}
 public int getVolume(){
      return volume;
}
 public void setVolume(int volume){
    this.volume=volume;
}
public void performFunction(){
      System.out.println("Playing music...");
}

 public void powerConsumption(){
  if(battery>0){
      battery-=7;
  }
}
public String toString(){
  return "SmartSpeaker|Brand:" +brand  +"|Battery:"+ battery  +"%|Volume:" +volume;
   }
}