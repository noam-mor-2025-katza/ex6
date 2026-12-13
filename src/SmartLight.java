public class SmartLight extends Device {
    private int brightness = 50;
    private int temperature = 3000;

    public SmartLight(String name) {
        super(name);
    }

    public SmartLight setBrightness(int value) {
        if (value >= 0 && value <= 100) {
            brightness = value;
        }
        return this;
    }

    public SmartLight setTemperature(int value) {
        if (value >= 2700 && value <= 6500) {
            temperature = value;
        }
        return this;
    }

    public void operate() {
        System.out.println(getName() + " is lighting at " + brightness + "% and " + temperature + "k");
    }

    public String toString() {
        return super.toString() + ", brightness: " + brightness + "%, temp: " + temperature + "k";
    }
}