package org.uob.a2.parser;

import org.uob.a2.engine.*;
import org.uob.a2.model.ResourceType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GraphCommand extends Command {
        public GraphCommand(List<String> words){
        super(words);
        this.words =words;
    }

    public void Command () {
        System.out.println("The command to graph will come here.");;
    }
    @Override
    public String execute(Context ctx){
        SimulationState state = ctx.state();

        if (words.size() < 2) {
            return "Please specify a resource to graph (e.g. graph wheat).";
        }

        String resourceName = words.get(1).toUpperCase();
        ResourceType resource;

        resource = ResourceType.valueOf(resourceName);

        List<Map<ResourceType,Integer>> history = state.getHistory();
        List<Integer> values = new ArrayList<>();
        if (history != null) {
            for (Map<ResourceType, Integer> snapshot : history) {
                if (snapshot != null) {
                    values.add(snapshot.getOrDefault(resource, 0));
                } else {
                    values.add(0);
                }
            }
        }

        values.add(state.getResourceAmount(resource));

        int max = 0;
        for (int value : values) {
            if (value > max) {
                max = value;
            }
        }

        StringBuilder builder = new StringBuilder();
        builder.append("Resource graph for ").append(resource.name()).append("\n");

        if (values.isEmpty()) {
            builder.append("No history recorded yet. Use tick to advance the simulation.");
            return builder.toString();
        }

        if (max == 0) {
            builder.append("All recorded values are zero.");
            return builder.toString();
        }

        final int maxBarWidth = 40;
        for (int i = 0; i < values.size(); i++) {
            int value = values.get(i);
            int barWidth = (max == 0) ? 0 : (int) Math.round((value / (double) max) * maxBarWidth);
            if (value > 0 && barWidth == 0) {
                barWidth = 1;
            }
            String bar = "#".repeat(Math.max(0, barWidth));
            builder.append("| ").append(bar).append(" ").append(value).append("\n");
        }

        

        return builder.toString().trim();
    };
}
