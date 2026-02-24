package org.uob.a2.parser;

import org.uob.a2.engine.*;
import org.uob.a2.model.*;
import java.util.List;

public class BakeCommand extends Command {
        public BakeCommand(List<String> words){
        super(words);
        this.words =words;
    }

    @Override
    public String execute(Context ctx){
        Bakery object = new Bakery();
        object.tick(ctx);
        return "Apple Pie: +1";
    }
}