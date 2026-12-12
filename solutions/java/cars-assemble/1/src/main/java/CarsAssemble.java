public class CarsAssemble {
    int baseRate = 221;
   
    public double productionRatePerHour(int speed) {
        double productionRate = baseRate * speed;
    
        if (speed >= 1 && speed <= 4) {
            return productionRate;
        } else if (speed <= 8) {
            return productionRate * 0.9;
        } else if (speed == 9) {
            return productionRate * 0.8;
        } else {
            return productionRate * 0.77;
        }
    }

    public double productionRatePerMin(int speed){
            return productionRatePerHour(speed)/60;
        }

    public int workingItemsPerMinute(int speed) {
        double prodRatePerMin = productionRatePerMin(speed);
       

    
       return (int) (prodRatePerMin);
    }
}
