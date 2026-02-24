package org.uob.a2.model;

import org.uob.a2.engine.*;


public class Mill extends Converter implements Tickable{
    

    public Mill(){
        super("mill", ResourceType.CORN, 5, ResourceType.FEED, 2);
    }

    @Override
    public void convert(Context ctx){
        if (ctx.state() == null || ctx.engine() == null){
            return;
        }
        if (hasAllResources(ctx.state())){
        ctx.state().removeResource(ResourceType.CORN, 5);
        ctx.state().addResource(getOutput(), getOutputAmount()); }
        else 
            System.out.println("Not enough corns.");
    }
    public boolean hasAllResources(SimulationState state){
        int availableCorn = state.getResourceAmount(ResourceType.CORN);
        if(availableCorn >= 5)
        return true;
        else 
        {
            return false;
}
    }

    @Override
    public void tick(Context ctx){
        convert(ctx);
    }

    @Override
    public String toCSV() {
        String string = "Mill" + "," + name + "," + getOutput()+ "," +Integer.toString(getOutputAmount());
        return string;
    }
}
