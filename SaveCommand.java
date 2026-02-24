package org.uob.a2.parser;

import org.uob.a2.engine.*;
import java.util.List;

public class SaveCommand extends Command {
        public SaveCommand(List<String> words){
        super(words);
        this.words =words;
    }

    public void Command () {
        System.out.println("The command to save will come here.");;
    }
    @Override
    public String execute(Context ctx){
        if (ctx == null || ctx.engine() == null) {
            return "error: no engine/context";
        }
        String filename = (words != null && !words.get(1).isEmpty())
                ? words.get(1)
                : "save.csv";
        return ctx.engine().save(filename);
    }
    }
