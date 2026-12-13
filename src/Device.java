public abstract class Device {
    private static int nextId = 1000;
    private int id;
    private String name;
    private boolean poweredOn;

    public Device(String name) {
        this.name = name;
        id = nextId++;
        poweredOn = false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public final boolean isPoweredOn() {
        return poweredOn;
    }

    public final void turnOn() {
        poweredOn = true;
    }

    public final void turnOff() {
        poweredOn = false;
    }

    public abstract void operate();

    public String toString() {
        String s = "off";
        if (poweredOn) {
            s = "on";
        }
        return "id " + id + " - " + name + " (" + s + ")";
    }
}