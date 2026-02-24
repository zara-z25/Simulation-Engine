package org.uob.a2.engine;

import org.uob.a2.model.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;


//extras
import java.util.Formatter;
import java.util.Scanner;
public class Engine {

    private SimulationState state;
    private int currentTick = 0;
    private int credits = 0;
    private int metal = 0;
    private int ore = 0;
    private String csvFileName;


    
    // USED FOR TESTING
    public void initialiseDefaults() {
        if (state == null) {
            return;
        }
        
        if (state.getProducers().isEmpty()) {
            state.getProducers().add(new WheatField());
            state.getProducers().add(new CornField());
            state.getProducers().add(new AppleTree());
            state.getProducers().add(new Well());
        }
        if (state.getConverters().isEmpty()) {
            state.getConverters().add(new Mill());
            state.getConverters().add(new Chickens());
        }
        
        if (state.getConsumers().isEmpty()) {
            state.getConsumers().add(new Bakery());
        }
    }

    public Engine (SimulationState state){
        this.state = state;
        if (this.state != null && this.state.getResourceAmount(ResourceType.CREDITS) == 0){
            this.state.updateResource(ResourceType.CREDITS, 1000);
        }
    }
    public int getCurrentTick(){
        return currentTick;
    }
    public String nextTick(){
        currentTick += 1;
        state.updateHistory();
        return Integer.toString(currentTick);
    }
    public String save(String filename){
        File dataDir = new File("data");
        File file = new File(dataDir, filename);
        try{
        if ( !file.exists() )
            file.createNewFile();
        FileWriter fw = new FileWriter(file);
        BufferedWriter writer = new BufferedWriter( fw );

        writer.write("CurrentTick," + getCurrentTick());
        writer.newLine();

        // for (ResourceType type : ResourceType.values()) {
        //     writer.write(type.name() + "," + state.getResourceAmount(type));
        //     writer.newLine();
        // }
        for (ResourceType type : ResourceType.values()) {
            writer.write(type.name() + "," + state.getResourceAmount(type));
            writer.newLine();
        }

        for (Producer p : state.getProducers()) {
            writer.write(p.toCSV());
            writer.newLine();
        }

        for (Converter c : state.getConverters()) {
            writer.write(c.toCSV());
            writer.newLine();
        }

        for (Consumer c : state.getConsumers()) {
            writer.write(c.toCSV());
            writer.newLine();
        }

        writer.close();
        fw.close();
        System.out.println("CSV file created at: " + csvFileName);

    }
        catch(IOException e){
            return "error";
        }
        return "file saved.";

    }
    public String load(String filename){
        File dataDir = new File("data");
        File file = new File(dataDir, filename);
        if(!file.exists())
            return "File does not exist.";
        try{
            FileReader fr = new FileReader((file));
            BufferedReader br = new BufferedReader(fr);

            String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts[0].equals("CurrentTick"))
                        currentTick = Integer.parseInt(parts[1]);
                    else{
                        ResourceType resource = ResourceType.valueOf(parts[0]);
                        int amount = Integer.parseInt(parts[1]);
                        state.addResource(resource, amount);
                    }
                }
                    return "file loaded.";
            }
                catch(IOException e){
                    return "error loading the file.";
    }
}
}