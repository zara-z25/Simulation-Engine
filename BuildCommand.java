package org.uob.a2.parser;

import org.uob.a2.engine.*;
import org.uob.a2.model.*;

import java.util.ArrayList;
import java.util.List;


public class BuildCommand extends Command {
    
    public BuildCommand(List<String> words){
        super(words);
        this.words = words;
    }

    @Override
    public String execute(Context ctx){
      SimulationState state = ctx.state();
        // String string;
        // ArrayList<String> entityList = new ArrayList<>();
        // entityList.add("wheat");
        // entityList.add("corn");
        // entityList.add("tree");
        // entityList.add( "well");
        // entityList.add( "mill");
        // entityList.add( "chickens");
        // entityList.add( "bakery");
        String buildEntity = words.get(1);

        String string = "";
        switch (buildEntity) {
          case "wheat":
            WheatField wheat = new WheatField();  
            wheat.produce(ctx);
            string = "Wheat field built. Wheat ready (10).";         
            break;
          case "tree":
            AppleTree apple = new AppleTree(); 
            string = "Apple tree planted. Apples growing (10)."; 
            apple.produce(ctx);          
            break;
          case "corn":
            CornField corn = new CornField();  
            corn.produce(ctx);
            string = "Corn field built. Corn added (10).";          
            break;
          case "well":
            Well well = new Well();  
            well.produce(ctx);
            string = "Well dug. Water flowing (2).";          
            break;
          case "mill":
            Mill mill = new Mill();  
            mill.convert(ctx);  
            string = "Mill built. Feed(2) is ready (used 5 corn).";     
            break;
          case "chickens":
            Chickens chickens = new Chickens();  
            chickens.convert(ctx);
            string = "Chicken coop built. Eggs(2) coming (used 1 feed).";          
            break;
          case "bakery":
            Bakery bakery = new Bakery();  
            // bakery.bakePie(ctx.state()); 
            bakery.consume(ctx);
            ctx.engine().nextTick();         
            string = "Bakery ready. Apple pie baked (used eggs, wheat, and apples).";
            break;
          default:
          string = "This entity cannot be built.";
            break;
        }
        return string;
    }
}
