public final class SmartLock extends Device {
    private boolean locked = true;

    public SmartLock(String name) {
        super(name);
    }

    public void lock() {
        locked = true;
    }

    public void unlock() {
        locked = false;
    }

    public void operate() {
        if (locked)
            System.out.println(getName() + " is locked");
        else
            System.out.println(getName() + " is unlocked");
    }

    public String toString() {
        if (locked) {
            return super.toString() + ", locked";
        }
        return super.toString() + ", unlocked";
    }
}