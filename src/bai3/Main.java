package bai3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        RemoteControl remote = new RemoteControl(5);

        while (true) {
            System.out.println("\n===== REMOTE CONTROL =====");
            System.out.println("1. Assign Command");
            System.out.println("2. Press Button");
            System.out.println("3. Undo");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Choose slot (0-4): ");
                    int slot = sc.nextInt();

                    System.out.println("Command:");
                    System.out.println("1. Light ON");
                    System.out.println("2. Light OFF");
                    System.out.println("3. Fan ON");
                    System.out.println("4. Fan OFF");
                    System.out.println("5. Set AC Temperature");

                    int cmd = sc.nextInt();
                    Command command = null;

                    switch (cmd) {
                        case 1:
                            command = new LightOnCommand(light);
                            break;
                        case 2:
                            command = new LightOffCommand(light);
                            break;
                        case 3:
                            command = new FanOnCommand(fan);
                            break;
                        case 4:
                            command = new FanOffCommand(fan);
                            break;
                        case 5:
                            System.out.print("Enter temperature: ");
                            int temp = sc.nextInt();
                            command = new ACSetTemperatureCommand(ac, temp);
                            break;
                    }

                    remote.setCommand(slot, command);
                    break;

                case 2:
                    System.out.print("Press slot: ");
                    int s = sc.nextInt();
                    remote.pressButton(s);
                    break;

                case 3:
                    remote.undo();
                    break;

                case 4:
                    System.out.println("Exit!");
                    return;
            }
        }
    }
}