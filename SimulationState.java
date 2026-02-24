package org.uob.a2.engine;

import org.uob.a2.model.*;

import java.util.List;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;

public class SimulationState {

    private List<Producer> producers;
    private List<Converter> converters= new ArrayList<>();
    private List<Consumer> consumers= new ArrayList<>();
    private int currentTick = 0;
    private Map<ResourceType, Integer> inventory = new EnumMap<>(ResourceType.class);
    private List<Map<ResourceType, Integer>> resourceHistory = new ArrayList<>();

    public SimulationState(){
        this.producers = new ArrayList<>();
        this.converters = new ArrayList<>();
        this.consumers = new ArrayList<>();
    }
    public List<Producer> getProducers() {
        return producers;
    }

    public List<Converter> getConverters() {
        return converters;
    }

    public List<Consumer> getConsumers() {
        return consumers;
    }
    // public int currentTick(){
    //     return state.getCurrentTick();
    // }
    // public int nextTick(){
    //     currentTick += 1;
    //     return state.currentTick();
    // }

    public void addResource(ResourceType resource, int amount){
        if (inventory.containsKey(resource)){
            int addition = inventory.getOrDefault(resource, 0) + amount;
            inventory.replace(resource, addition);
        }
        else{
        inventory.put(resource, amount);
        }
    }
    public void updateResource(ResourceType resource, int amount){
        inventory.put(resource, amount);
    }
    public int getResourceAmount(ResourceType resource){
        int resourceAmount = inventory.getOrDefault(resource, 0);
        return resourceAmount;
    }
    public boolean removeResource(ResourceType resource, int amount){
        int resourceAvailable = inventory.getOrDefault(resource, 0);
        int subtract = resourceAvailable - amount;
        if (resourceAvailable >= amount){
            // System.out.println("removed.");
            inventory.put(resource, subtract);
            return true;
        }
        else{
            System.out.println("not enough resources.");
            return false;}
    }
    public void updateHistory(){
        resourceHistory.add(new EnumMap<> (inventory));
    }
    public List<Map<ResourceType, Integer>> getHistory(){
        return resourceHistory;
    }
    public Map<ResourceType, Integer> getMap(){
        return inventory;
    }
}
