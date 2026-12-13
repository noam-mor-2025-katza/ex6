public class RGBLight extends SmartLight {
    private String color = "White";

    public RGBLight(String name) {
        super(name);
    }

    public RGBLight setColor(String color) {
        this.color = color;
        return this;
    }

    public void operate() {
        super.operate();
        System.out.println("color: " + color);
    }

    public String toString() {
        return super.toString() + ", color: " + color;
    }
}