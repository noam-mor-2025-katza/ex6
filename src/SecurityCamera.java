public class SecurityCamera extends Device {
    private boolean nightVision = false;

    public SecurityCamera(String name) {
        super(name);
    }

    public void setNightVision(boolean enabled) {
        nightVision = enabled;
    }

    public void operate() {
        if (nightVision) {
            System.out.println(getName() + " is recording, night vision on");
        } else {
            System.out.println(getName() + " is recording, night vision off");
        }
    }

    public String toString() {
        String nv = "off";
        if (nightVision) nv = "on";
        return super.toString() + ", night vision: " + nv;
    }
}