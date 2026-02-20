public class Sensor {
    private String location;
    private double reading;

    public Sensor(String location, double reading){
        if(reading>=-50 && reading<=50){
            this.reading=reading;
        }
        else {
            this.reading=0.0;
        }
    }

    public String getLocation() {
        return location;
    }

    public double getReading() {
        return reading;
    }
}
