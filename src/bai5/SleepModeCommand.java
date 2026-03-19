package bai5;
import java.util.*;

public class SleepModeCommand implements Command{
    private List<Command> commands = new ArrayList<>();

    public SleepModeCommand(Command... cmds) {
        commands.addAll(Arrays.asList(cmds));
    }

    @Override
    public void execute() {
        System.out.println(" Kích hoạt chế độ ngủ...");
        for (Command c : commands) {
            c.execute();
        }
    }
}
