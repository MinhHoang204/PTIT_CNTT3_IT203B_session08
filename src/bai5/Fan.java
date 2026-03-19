package bai5;

public class Fan implements Observer{
    private String speed = "OFF";

    public void setLow() {
        speed = "LOW";
    }

    @Override
    public void update(int temp) {
        if (temp > 30) {
            speed = "HIGH";
            System.out.println("⚡ Quạt tăng tốc HIGH");
        }
    }

    public String getStatus() {
        return "Fan: " + speed;
    }
}
