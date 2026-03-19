package bai3;
import java.util.Stack;

public class RemoteControl {
    private Command[] buttons;
    private Stack<Command> history;

    public RemoteControl(int size) {
        buttons = new Command[size];
        history = new Stack<>();
    }

    public void setCommand(int slot, Command command) {
        buttons[slot] = command;
    }

    public void pressButton(int slot) {
        if (buttons[slot] != null) {
            buttons[slot].execute();
            history.push(buttons[slot]);
        } else {
            System.out.println("No command assigned!");
        }
    }

    public void undo() {
        if (!history.isEmpty()) {
            Command last = history.pop();
            last.undo();
        } else {
            System.out.println("Nothing to undo!");
        }
    }
}