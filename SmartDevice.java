// Abstract class sebagai induk device
public abstract class SmartDevice {

    protected String ipAddress;

    public SmartDevice(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    // Method abstract (tanpa body, WAJIB titik koma)
    public abstract void turnOn();
}