package org.uob.a2.model;

import org.uob.a2.engine.*;
public class Bakery extends Consumer implements Tickable {

    private int pieAmount = 0;
    public Bakery(){
        super("Bakery", ResourceType.EGGS, 4);
    }

    @Override
    public void consume(Context ctx){
        SimulationState state = ctx.state();
        if (state == null){
            return;
        }

        bakePie(state);
    }

    private void bakePie(SimulationState state){
        if (state.removeResource(consumedResource, amount)){
            pieAmount += 1;
            state.addResource(ResourceType.APPLEPIE, 1);
        }
    }
    @Override
    public void tick(Context ctx){
        consume(ctx);
        ctx.engine().nextTick();
    }

    @Override
    public String toCSV(){
        String string = "Bakery" + "," + "Bakery" + "," + "ApplePie" + "," + pieAmount;
        return string;
    } 
}
