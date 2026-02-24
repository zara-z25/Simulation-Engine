package org.uob.a2.parser;

import org.uob.a2.engine.*;
//import java.util.List;

public class InvalidCommand extends Command {
        // public InvalidCommand(List<String> words){}

    @Override
    public String execute(Context ctx){
        String string = "Invalid command. Type 'help' to see the list of available commands.\n";
        return string;
    };
}



