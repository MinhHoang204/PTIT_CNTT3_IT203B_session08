package bai1;

public class HardwareConnection {
    private static HardwareConnection instance;
    private HardwareConnection() {
        System.out.println("HardwareConnection created!");
    }

    public static HardwareConnection getInstance() {
        if (instance == null) {
            instance = new HardwareConnection();
        }
        return instance;
    }

    public void connect() {
        System.out.println("Connected to hardware!");
    }

    public void disconnect() {
        System.out.println("Disconnected from hardware!");
    }
}
