package bai2;

import java.util.Random;
public class OldThermometer {
    public int getTemperatureFahrenheit() {
        // giả lập nhiệt độ
        return 70 + new Random().nextInt(20); // 70-90°F
    }
}