public class SmartHomeManager {

    private Device[] generateDevices() {
        Device[] list = new Device[10];

        list[0] = new SmartLight("Living Room Light").setBrightness(80).setTemperature(4000);
        list[1] = new SmartLight("Kitchen Light").setBrightness(60).setTemperature(5000);

        RGBLight g = new RGBLight("Gaming Room Light");
        g.setColor("Blue");
        g.setBrightness(90).setTemperature(3500);
        list[2] = g;

        RGBLight b = new RGBLight("Bedroom Light");
        b.setColor("Purple");
        b.setBrightness(30).setTemperature(2700);
        list[3] = b;

        Thermostat t1 = new Thermostat("Living Room AC");
        t1.setTargetTemperature(24);
        list[4] = t1;

        Thermostat t2 = new Thermostat("Bedroom AC");
        t2.setTargetTemperature(20);
        list[5] = t2;

        SecurityCamera c1 = new SecurityCamera("Entrance Camera");
        c1.setNightVision(true);
        list[6] = c1;

        SecurityCamera c2 = new SecurityCamera("Garden Camera");
        c2.setNightVision(false);
        list[7] = c2;

        SmartLock f = new SmartLock("Front Door");
        list[8] = f;

        SmartLock back = new SmartLock("Back Door");
        back.unlock();
        list[9] = back;

        return list;
    }

    public void printDevices(Device[] devices) {
        for (int i = 0; i < devices.length; i++) {
            System.out.println(devices[i]);
        }
    }

    public void operateActiveDevices(Device[] devices) {
        for (Device d : devices) {
            if (d.isPoweredOn()) {
                d.operate();
            }
        }
    }

    public int countActiveDevices(Device[] devices) {
        int c = 0;
        for (int i = 0; i < devices.length; i++) {
            if (devices[i].isPoweredOn()) {
                c++;
            }
        }
        return c;
    }

    public void turnOffAllDevices(Device[] devices) {
        for (Device d : devices) {
            d.turnOff();
        }
    }

    public void start() {
        Device[] devices = generateDevices();
        printDevices(devices);

        devices[0].turnOn();
        devices[2].turnOn();
        devices[4].turnOn();
        devices[6].turnOn();
        devices[9].turnOn();

        System.out.println();
        System.out.println("devices on: " + countActiveDevices(devices));

        System.out.println();
        operateActiveDevices(devices);

        devices[2].turnOff();
        System.out.println();
        System.out.println("devices on: " + countActiveDevices(devices));

        turnOffAllDevices(devices);
        System.out.println("devices on: " + countActiveDevices(devices));

        System.out.println();
        printDevices(devices);
    }
}