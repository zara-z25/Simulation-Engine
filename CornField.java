package org.uob.a2.model;
import org.uob.a2.engine.*;


public class CornField extends Producer implements Tickable{
     
    public CornField(){  
        super("cornfield", ResourceType.CORN, 10);
    }

    @Override
    public void produce(Context ctx){
        if (ctx.state() == null || ctx.engine() == null){
            return;
        }
        ctx.state().addResource(getProduct(), getAmount());
    }

    @Override
    public String toCSV(){
        String string = "CornField" + "," + name + "," + product.name()+ "," +Integer.toString(amount);
        return string;
    } 

    @Override
    public void tick(Context ctx){
        produce(ctx);
    }

}
