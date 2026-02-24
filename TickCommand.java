package org.uob.a2.parser;

import org.uob.a2.engine.*;
import java.util.List;

public class TickCommand extends Command {
        public TickCommand(List<String> words){
        super(words);
        this.words =words;
    }

    @Override
    public String execute(Context ctx){
        ctx.engine().nextTick();
        return "[" + ctx.engine().getCurrentTick()+"]";
    };
}