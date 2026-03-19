package bai5;

public class Light {
    private boolean isOn = true;

    public void off() {
        isOn = false;
    }

    public String getStatus() {
        return isOn ? "ON" : "OFF";
    }
}
