package bai5;

public class FanSetLowCommand implements Command{
    private Fan fan;

    public FanSetLowCommand(Fan fan) {
        this.fan = fan;
    }

    public void execute() {
        fan.setLow();
    }
}
