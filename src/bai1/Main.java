package bai1;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HardwareConnection connection = null;
        Device device = null;

        while (true) {
            System.out.println("\n===== SMART HOME MENU =====");
            System.out.println("1. Connect Hardware");
            System.out.println("2. Create Device");
            System.out.println("3. Turn ON Device");
            System.out.println("4. Turn OFF Device");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    connection = HardwareConnection.getInstance();
                    connection.connect();
                    break;

                case 2:
                    System.out.println("Choose device type:");
                    System.out.println("1. Light");
                    System.out.println("2. Fan");
                    System.out.println("3. AirConditioner");

                    int type = sc.nextInt();
                    DeviceFactory factory = null;

                    switch (type) {
                        case 1:
                            factory = new LightFactory();
                            break;
                        case 2:
                            factory = new FanFactory();
                            break;
                        case 3:
                            factory = new AirConditionerFactory();
                            break;
                        default:
                            System.out.println("Invalid choice!");
                            continue;
                    }

                    device = factory.createDevice();
                    System.out.println("Device created!");
                    break;

                case 3:
                    if (device != null) {
                        device.turnOn();
                    } else {
                        System.out.println("No device created!");
                    }
                    break;

                case 4:
                    if (device != null) {
                        device.turnOff();
                    } else {
                        System.out.println("No device created!");
                    }
                    break;

                case 5:
                    if (connection != null) {
                        connection.disconnect();
                    }
                    System.out.println("Exit program!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}