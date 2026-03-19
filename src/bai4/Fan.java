package bai4;

public class Fan implements Observer {
    @Override
    public void update(int temperature) {
        if (temperature < 20) {
            System.out.println("Fan OFF (too cold)");
        } else if (temperature <= 25) {
            System.out.println("Fan running at MEDIUM speed");
        } else {
            System.out.println("Fan running at HIGH speed");
        }
    }
}