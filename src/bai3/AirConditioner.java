package bai3;

public class AirConditioner {
    private int temperature = 25;

    public void setTemperature(int temp) {
        System.out.println("AC set to " + temp + "°C");
        this.temperature = temp;
    }

    public int getTemperature() {
        return temperature;
    }
}
