package org.uob.a2.parser;
import org.uob.a2.engine.*;
import java.util.List;
import org.uob.a2.model.*;

public class CheatCommand  extends Command{
    public CheatCommand(List<String> words){
        super(words);
        this.words =words;
    }

    public void Command () {
        System.out.println("The command to cheat will come here.");;
    }
    @Override
    public String execute(Context ctx){
        SimulationState state = ctx.state();
        Engine engine = ctx.engine();

        int creditsBefore = state.getResourceAmount(ResourceType.CREDITS);

        state.addResource(ResourceType.CREDITS, 1000);
        state.addResource(ResourceType.METAL, 500);
        state.addResource(ResourceType.ORE, 500);
        state.addResource(ResourceType.WHEAT, 300);
        state.addResource(ResourceType.CORN, 300);
        state.addResource(ResourceType.WATER, 200);
        state.addResource(ResourceType.FEED, 200);
        state.addResource(ResourceType.EGGS, 150);
        state.addResource(ResourceType.APPLES, 150);

        int creditsAfter = state.getResourceAmount(ResourceType.CREDITS);

        engine.nextTick();

        return "Cheat activated. Credits " + creditsBefore + " -> " + creditsAfter +
                ". Other resources boosted for testing.";
    };
}
