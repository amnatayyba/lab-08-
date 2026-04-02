public class Demo{
    public static void main (String[] args){

SmartDevice d1=new SmartWatch("Apple",80,1080);
SmartDevice d2=new SmartSpeaker("Samsung",70,10);
SmartDevice d3=new SmartCamera("Sony",60,true);

SmartDevice[] devices={d1,d2,d3};

System.out.println("__Object before modification__");
   for(SmartDevice d: devices){
       System.out.println(d);
}
//loop#1 (instance of)
for (SmartDevice d:devices){
  if (d instanceof SmartWatch){
      ((SmartWatch)d).setStepCount(2500);
  }
}
//loop#2 (instance of +condition)
for (SmartDevice d:devices){
   if(d instanceof SmartSpeaker){
       SmartSpeaker speaker=(SmartSpeaker)d;
if(speaker.getVolume()<15){
   speaker.setVolume(20);
    }  
  }
}
 
  System.out.println("\n__object after modification__");
   for(SmartDevice d: devices){
      System.out.println(d);
    }
  }
}


