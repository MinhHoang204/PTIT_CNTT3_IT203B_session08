package bai4;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TemperatureSensor sensor = new TemperatureSensor();

        while (true) {
            System.out.println("\n===== SMART TEMPERATURE SYSTEM =====");
            System.out.println("1. Register Fan");
            System.out.println("2. Register Humidifier");
            System.out.println("3. Change Temperature");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sensor.attach(new Fan());
                    System.out.println("Fan registered!");
                    break;

                case 2:
                    sensor.attach(new Humidifier());
                    System.out.println("Humidifier registered!");
                    break;

                case 3:
                    System.out.print("Enter new temperature: ");
                    int temp = sc.nextInt();
                    sensor.setTemperature(temp);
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