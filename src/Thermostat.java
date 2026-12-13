public class Thermostat extends Device {
    private int targetTemperature = 22;

    public Thermostat(String name) {
        super(name);
    }

    public void setTargetTemperature(int value) {
        if (value >= 16 && value <= 30)
            targetTemperature = value;
    }

    public void operate() {
        System.out.println(getName() + " setting temp to " + targetTemperature + "c");
    }

    public String toString() {
        return super.toString() + ", target temp: " + targetTemperature;
    }
}