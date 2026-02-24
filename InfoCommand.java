package org.uob.a2.parser;
import org.uob.a2.engine.Context;
import org.uob.a2.engine.SimulationState;
import org.uob.a2.engine.Producer;
import org.uob.a2.engine.Consumer;
import org.uob.a2.engine.Converter;
import java.util.ArrayList;
import java.util.List;
import org.uob.a2.model.ResourceType;

public class InfoCommand extends Command {
    public InfoCommand(List<String> words){
        super(words);
        this.words =words;
    }

    @Override
    public String execute(Context ctx){
        SimulationState state = ctx.state();
        if (words.size() < 2){
            return "Usage: info <resources|entities>";
        }

        String topic = words.get(1).toLowerCase();
        if (topic.equals("resources")){
            return describeResources(state);
        }
        if (topic.equals("entities")){
            return describeEntities(state);
        }
        return "Unknown info topic '" + words.get(1) + "'.";
    };

    private String describeResources(SimulationState state){
        StringBuilder builder = new StringBuilder();
        builder.append("Resources:\n");
        for (ResourceType type : ResourceType.values()){
            if (type == ResourceType.CREDITS){
                continue;
            }
            builder.append(type.name())
                   .append(": ")
                   .append(state.getResourceAmount(type))
                   .append("\n");
        }
        builder.append("Credits: ")
               .append(state.getResourceAmount(ResourceType.CREDITS));
        return builder.toString().trim();
    }

    private String describeEntities(SimulationState state){
        List<String> lines = new ArrayList<>();

        List<Producer> producers = state.getProducers();
        if (producers != null && !producers.isEmpty()){
            lines.add("Producers:");
            for (Producer producer : producers){
                lines.add(" - " + producer.getName() + " (+" + producer.getAmount() + " " + producer.getProduct() + ")");
            }
        }

        List<Converter> converters = state.getConverters();
        if (converters != null && !converters.isEmpty()){
            lines.add("Converters:");
            for (Converter converter : converters){
                lines.add(" - " + converter.getName() + " (" +
                        converter.getInputAmount() + " " + converter.getInput() + " -> " +
                        converter.getOutputAmount() + " " + converter.getOutput() + ")");
            }
        }

        List<Consumer> consumers = state.getConsumers();
        if (consumers != null && !consumers.isEmpty()){
            lines.add("Consumers:");
            for (Consumer consumer : consumers){
                lines.add(" - " + consumer.getName() + " (" + consumer.getAmount() + " " + consumer.getProduct() + ")");
            }
        }

        if (lines.isEmpty()){
            return "No entities registered.";
        }

        return String.join("\n", lines);
    }
}
