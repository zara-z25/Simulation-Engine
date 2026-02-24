package org.uob.a2.parser;

import java.util.Scanner;

import org.uob.a2.engine.Context;
import org.uob.a2.engine.Engine;
import org.uob.a2.engine.SimulationState;
import org.uob.a2.model.ResourceType;

import java.util.List;
import java.io.*;

import java.util.ArrayList;



public class Parser {
    static Scanner inputDevice = new Scanner(System.in);
    
    public String takeCommand(){
        String question = "Enter a command:";
        System.out.println(question);
        String userCommand = inputDevice.nextLine();

        return userCommand;
    }
    

    public Command parse(String command){
       List<String> commandList = new ArrayList<>();
       String lowerCommand = command.trim().toLowerCase();
       String[] words = lowerCommand.split(" ");

       
       for (String word: words){
        commandList.add(word);
       }
       {
       if (commandList.get(0).equals("build") || commandList.get(0).equals("b")){
        BuildCommand obj1 = new BuildCommand(commandList);
        return obj1;
       }
       else if (commandList.get(0).equals("info") || commandList.get(0).equals("i")){
        InfoCommand obj1 = new InfoCommand(commandList);
        return obj1;
       }
       else if (commandList.get(0).equals("graph") || commandList.get(0).equals("g")){
        GraphCommand obj1 = new GraphCommand(commandList);
        return obj1;
       }
       else if (commandList.get(0).equals("save") || commandList.get(0).equals("s")){
        SaveCommand obj1 = new SaveCommand(commandList);
        return obj1;
       }
       else if (commandList.get(0).equals("load") || commandList.get(0).equals("l")){
        LoadCommand obj1 = new LoadCommand(commandList);
        return obj1;
       }
       else if (commandList.get(0).equals("tick") || commandList.get(0).equals("t")){
        TickCommand obj1 = new TickCommand(commandList);
        return obj1;
       }
       else if (commandList.get(0).equals("help")){
        HelpCommand obj1 = new HelpCommand(commandList);

        return obj1;
       }
       else if (commandList.get(0).equals("bake")){
        BakeCommand obj1 = new BakeCommand(commandList);
        return obj1;
       }
       else if (commandList.get(0).equals("cheat")){
        CheatCommand obj1 = new CheatCommand(commandList);
        return obj1;
       }
       else if (commandList.get(0).equals("quit")){
        QuitCommand obj1 = new QuitCommand(commandList);
        return obj1;
       }
       else if (commandList.get(0).equals("")){
        TickCommand obj1 = new TickCommand(commandList);
        return obj1;}
       else {
        InvalidCommand obj1 = new InvalidCommand();
        return obj1;
       }
    }
    }


}