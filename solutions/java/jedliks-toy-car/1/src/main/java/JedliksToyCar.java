public class JedliksToyCar {
    int distance=0;
    int battery=100;
    public static JedliksToyCar buy() {
        return new JedliksToyCar();
    }

    public String distanceDisplay() {
        return String.format("Driven %s meters", distance);
    }

    public String batteryDisplay() {
        if (battery <= 0) {
            return "Battery empty";
        }
        return String.format("Battery at %d%%", battery);
    }

    public void drive() {
        if(battery > 0){
            distance += 20;
            battery -= 1;
        }
        
                       
    }
}
