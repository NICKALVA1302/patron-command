/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import java.util.Stack;

/**
 *
 * @author Nick
 */
public class RemoteControl {
    private Command[] commands;
    private Stack<Command> commandHistory;
    
    public RemoteControl() {
        commands = new Command[10];
        commandHistory = new Stack<>();
    }
    
    public void setCommand(int slot, Command command) {
        commands[slot] = command;
    }
    
    public void pressButton(int slot) {
        if (commands[slot] != null) {
            commands[slot].execute();
            commandHistory.push(commands[slot]);
        }
    }
    
    public void pressUndo() {
        if (!commandHistory.isEmpty()) {
            Command lastCommand = commandHistory.pop();
            lastCommand.undo();
        }
    }
    
    public boolean hasHistory() {
        return !commandHistory.isEmpty();
    }
    
    public Command getCommand(int slot) {
        return commands[slot];
    }
    
    public String getLastCommandDescription() {
        if (!commandHistory.isEmpty()) {
            return commandHistory.peek().getDescription();
        }
        return "Sin comandos ejecutados";
    }
}
