package bai5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        TemperatureSensor sensor = new TemperatureSensor();
        sensor.attach(fan);
        sensor.attach(ac);

        Command lightOff = new LightOffCommand(light);
        Command acSet = new ACSetTempCommand(ac);
        Command fanLow = new FanSetLowCommand(fan);

        Command sleepMode = new SleepModeCommand(lightOff, acSet, fanLow);

        while (true) {
            System.out.println("\n===== SMART HOME =====");
            System.out.println("1. Kích hoạt chế độ ngủ");
            System.out.println("2. Thay đổi nhiệt độ");
            System.out.println("3. Xem trạng thái thiết bị");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    sleepMode.execute();
                    break;

                case 2:
                    System.out.print("Nhập nhiệt độ: ");
                    int temp = Integer.parseInt(sc.nextLine());
                    sensor.setTemperature(temp);
                    break;

                case 3:
                    System.out.println(" Light: " + light.getStatus());
                    System.out.println(" " + fan.getStatus());
                    System.out.println(" " + ac.getStatus());
                    break;

                case 4:
                    return;
            }
        }
    }
}