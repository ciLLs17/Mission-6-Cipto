// Class utama
public class MainHub {
    public static void main(String[] args) {

        //!Upcasting: objek SmartLamp disimpan ke tipe SmartDevice
        SmartDevice device = new SmartLamp("192.168.10.2");

        //!Memanggil method dari abstract class
        device.turnOn();

        //!Downcasting: ubah kembali ke SmartLamp
        SmartLamp lamp = (SmartLamp) device;

        //!Memanggil method khusus SmartLamp
        lamp.connectWifi();
    }
}