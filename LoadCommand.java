package org.uob.a2.parser;

import org.uob.a2.engine.*;
import java.util.List;

public class LoadCommand extends Command {
        public LoadCommand(List<String> words){
        super(words);
        this.words =words;
    }

    public void Command () {
        System.out.println("The command to load will come here.");;
    }
    @Override
    public String execute(Context ctx){
        String filename = words.get(1);
        return ctx.engine().load(filename);
    }
}