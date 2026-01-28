public class App {
    public static void main(String[] args) throws Exception {

        TirePressureMonitor tpm = new TirePressureMonitor(1.8, 2.5);

        tpm.tirePressure = 2.1;
        tpm.updateHUD();

    }
}

class TirePressureMonitor{

    double minPressure = 1.6;
    double maxPressure = 2.6;
    double tirePressure = 0;

    public TirePressureMonitor(double minPressure, double maxPressure) {
        this.minPressure = minPressure;
        this.maxPressure = maxPressure;
    }

        public void updateHUD(){
            System.out.println("Tire pressure: " + tirePressure);
            if(tirePressure > minPressure && tirePressure < maxPressure){
                System.out.println("Tire pressure OK");
            } else {
                System.out.println("Check the tire pressure!");
            }
            
        }


}