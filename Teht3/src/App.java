public class App {
    public static void main(String[] args) throws Exception {

TirePressureMonitor tpm = new TirePressureMonitor(1.8,2.5);
tpm.setTirePressure(2.2);
tpm.updateHUD();

    }
}
abstract class Device{

    public boolean deviceOn;

    public abstract void turnOnOff();

}

class TirePressureMonitor extends Device{

    private double minPressure = 1.6;
    private double maxPressure = 2.6;
    private double tirePressure = 0;

    @Override
    public void turnOnOff() {
        if(deviceOn){
            deviceOn = false;
            System.out.println("Device is off");
        }else{
            deviceOn = true;
            System.out.println("Device is on");
        }

    }
    
    

    public TirePressureMonitor(double minPressure, double maxPressure) {
        this.minPressure = minPressure;
        this.maxPressure = maxPressure;
    }

        public void updateHUD(){
            if(deviceOn){
                System.out.println("Tire pressure: " + tirePressure);
                if(tirePressure >= minPressure && tirePressure <= maxPressure){
                    System.out.println("Tire pressure OK");
                } else {
                    System.out.println("Check the tire pressure!");
                }
            }
        }

        public void setTirePressure(double tirePressure){
            this.tirePressure = tirePressure;
        }

}

