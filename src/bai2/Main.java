package bai2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // dùng cảm biến cũ thông qua Adapter
        OldThermometer oldThermometer = new OldThermometer();
        TemperatureSensor sensor = new ThermometerAdapter(oldThermometer);

        SmartHomeFacade smartHome = new SmartHomeFacade(sensor);
        while (true) {
            System.out.println("\n===== SMART HOME =====");
            System.out.println("1. View Temperature");
            System.out.println("2. Leave Home");
            System.out.println("3. Sleep Mode");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    smartHome.getCurrentTemperature();
                    break;
                case 2:
                    smartHome.leaveHome();
                    break;
                case 3:
                    smartHome.sleepMode();
                    break;
                case 4:
                    System.out.println("Exit!");
                    return;
                default:
                    System.out.println("Invalid!");
            }
        }
    }
}