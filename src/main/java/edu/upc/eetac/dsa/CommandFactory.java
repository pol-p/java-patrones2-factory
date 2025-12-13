package edu.upc.eetac.dsa;

import edu.upc.eetac.dsa.command.Command;
import java.util.HashMap;

public class CommandFactory {

    private static CommandFactory instance;
    private HashMap<String, Command> memoria;

    private CommandFactory() {
        this.memoria = new HashMap<>();
    }
//PAtron de diseño I Singleton
    public static CommandFactory getInstance() {
        if (instance == null) {
            instance = new CommandFactory();
        }
        return instance;
    }


    public Command getCommand(String name) {
        Command command = memoria.get(name);

        if (command == null) {
            String packageName = "edu.upc.eetac.dsa.command.";

            try {
                Class<?> c = Class.forName(packageName + name);
                command = (Command) c.newInstance();
                memoria.put(name, command);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return command;
    }

    public int numCommands() {
        return this.memoria.size();
    }

    public void clear() {
        this.memoria.clear();
    }
}