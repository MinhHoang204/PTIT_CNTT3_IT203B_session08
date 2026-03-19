package bai1;

public class AirConditioner implements Device {
        @Override
        public void turnOn() {
            System.out.println("AirConditioner is ON");
        }

        @Override
        public void turnOff() {
            System.out.println("AirConditioner is OFF");
        }
}
