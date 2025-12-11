package edu.upc.eetac.dsa.command;

public class CopyCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Copying...");
    }
}