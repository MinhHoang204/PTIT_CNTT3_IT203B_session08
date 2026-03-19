package bai2;

public class SmartHomeFacade {
    private Light light;
    private Fan fan;
    private AirConditioner ac;
    private TemperatureSensor sensor;

    public SmartHomeFacade(TemperatureSensor sensor) {
        this.light = new Light();
        this.fan = new Fan();
        this.ac = new AirConditioner();
        this.sensor = sensor;
    }

    // Rời nhà
    public void leaveHome() {
        System.out.println("\n--- Leave Home Mode ---");
        light.turnOff();
        fan.turnOff();
        ac.turnOff();
    }

    // Chế độ ngủ
    public void sleepMode() {
        System.out.println("\n--- Sleep Mode ---");
        light.turnOff();
        fan.setLowSpeed();
        ac.setTemperature(28);
    }

    // Lấy nhiệt độ
    public void getCurrentTemperature() {
        double temp = sensor.getTemperatureCelsius();
        System.out.printf("Current temperature: %.2f°C\n", temp);
    }
}
