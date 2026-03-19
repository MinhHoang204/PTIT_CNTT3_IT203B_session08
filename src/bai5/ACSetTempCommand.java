package bai5;

public class ACSetTempCommand implements Command{
    private AirConditioner ac;

    public ACSetTempCommand(AirConditioner ac) {
        this.ac = ac;
    }

    public void execute() {
        ac.setTemperature(28);
    }
}