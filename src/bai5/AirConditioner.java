package bai5;

public class AirConditioner implements Observer {
    private int temperature = 25;

    public void setTemperature(int temp) {
        this.temperature = temp;
    }

    @Override
    public void update(int temp) {
        if (temp > 30) {
            temperature = 26;
            System.out.println(" Điều hòa tự giảm xuống 26°C");
        }
    }

    public String getStatus() {
        return "AC: " + temperature + "°C";
    }
}
