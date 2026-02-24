package org.uob.a2;
import org.uob.a2.engine.*;
import org.uob.a2.model.ResourceType;
import org.uob.a2.parser.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Parser parser = new Parser();
        SimulationState state = new SimulationState();
        Engine engine = new Engine(state);

        Context ctx = new Context(engine, state);

        // System.out.println(object.execute(ctx));
        // System.out.println(engine.save("csv_file_whatever.csv"));
       // ensure data dir exists

       System.out.println("Welcome to the simulation. Type 'quit' to exit.");
       System.out.print("\n[" + engine.getCurrentTick() + "] >> ");
       while (true) {
        // if (!scanner.hasNextLine()) {
        //     break;
        // }
        String userInput = parser.takeCommand();
        Command object = parser.parse(userInput);
        String output = object.execute(ctx);
        System.out.println(output);
        if (object instanceof QuitCommand){
            break;
        }
        System.out.print("\n[" + engine.getCurrentTick() + "] >> ");
       }


    } }
