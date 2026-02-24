package org.uob.a2.model;

import org.uob.a2.engine.*;

public class Chickens  extends Converter implements Tickable{
    public Chickens(){
        super("mill", ResourceType.FEED, 1, ResourceType.EGGS, 2);
    }

    @Override
    public void convert(Context ctx){
        if (ctx.state() == null || ctx.engine() == null){
            return;
        }

        if (hasAllResources(ctx.state())){
            ctx.state().removeResource(ResourceType.FEED, 1);
            ctx.state().addResource(getOutput(), getOutputAmount()); }
            else 
                System.out.println("Not enough Chicken Feeds.");
    }

    public boolean hasAllResources(SimulationState state){
        int availableFeed = state.getResourceAmount(ResourceType.FEED);
        if(availableFeed >= 1)
        return true;
        else 
            return false;
}

    @Override
    public void tick(Context ctx){
        convert(ctx);
    }

    @Override
    public String toCSV() {
        String string = "Chickens" + "," + name + "," + getOutput()+ "," +Integer.toString(getOutputAmount());
        return string;
    }   
}
