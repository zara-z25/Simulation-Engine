package org.uob.a2.parser;
import org.uob.a2.engine.*;
import java.util.List;

public class HelpCommand extends Command{
    private String buildHelp = "build|b <entity>\n" + //
                "Creates a new entity if you have enough resources.\n" + //
                "Examples:\n" + //
                " build wheatfield\n" + //
                " build cornfield\n" + //
                " build appletree\n" + //
                " build well\n" + //
                " build mill\n" + //
                " build chicken\n" + //
                " build bakery";
                //1
    private String tickHelp = "tick|t\n" + //
                "Advances the simulation by one step.\n";
                //2
    private String graphHelp = "graph|g <resource>\n" + //
                "Displays a text-based graph of the specified resource over time.\n" + //
                "Example:\n" + //
                " graph wheat\n" + //
                " graph eggs"; 
                //3
    private String saveHelp = "save|s <filename>\n" + //
                "Saves the current simulation state to a file.";
                //4
    private String loadHelp = "load|l\n" + //
    "Loads a previously saved simulation state from a file";
    //5
    private String cheatHelp = "cheat\n" + //
                "Adds a large amount of each resource for testing.";
    private String bakeHelp = "Final action for consumers.\n" + //
                "Bakery requires:\n" + //
                " 10 wheat, 5 eggs, 2 apples, 1 water\n" + //
                "Produces: apple pie\n" + //
                "This completes the simulation goal.";
    private String quitHelp = "quit\n" + //
                "Exits the simulation.";
    private String infoHelp = "info|i <resources|entities>\n" + //
                "Shows simulation information.\n" + //
                "\n" + //
                " info resources   → list all resources and amounts.\n" + //
                " info entities    → list all existing producers, converters and consumers.\n";
    private String help = "Available commands:\n" + //
                " build|b <entity>        Build a new producer, converter or consumer.\n" + //
                " info|i <resources|entities>   Show current resource amounts or list all entities.\n" + //
                " graph|g <resource>      Display a graph of this resource over time.\n" + //
                " save|s <filename>       Save the current simulation state to a file.\n" + //
                " load|l <filename>       Load a simulation state from a file.\n" + //
                " tick|t                  Advance the simulation by one tick.\n" + //
                " help <topic>            Show help on a specific command.\n" + //
                " cheat                   Add large amounts of all resources.\n" + //
                " deliver <bakery name>   Perform the final action (deliver apple pie).\n" + //
                " quit                    Exit the game.";
        public HelpCommand(List<String> words){
        super(words);
        this.words = words;
    }

    public void Command () {
        System.out.println("The command to help will come here.");;
    }
    @Override
    public String execute(Context ctx){
    String topic = words.size() > 1 ? words.get(1).toLowerCase() : "general";
    if (topic.equals("build") || topic.equals("b"))         //1
      return buildHelp;
    else if (topic.equals("tick") || topic.equals("t"))     //2
        return tickHelp;
    else if (topic.equals("graph") || topic.equals("g"))    //3
        return graphHelp;
    else if (topic.equals("save") || topic.equals("s"))     //4
        return saveHelp;
    else if (topic.equals("load") || topic.equals("l"))     //5
        return loadHelp;
    else if (topic.equals("cheat"))   //6
        return cheatHelp;
    else if (topic.equals("bake"))   //7
        return bakeHelp;
    else if (topic.equals("quit"))   //8
        return quitHelp;
    else if (topic.equals("info"))   //6
        return infoHelp;
    else 
        return help;
    };
}
