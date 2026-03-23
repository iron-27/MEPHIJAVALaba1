package org.example;

import java.io.File;

public class Main {
    public static void main(String[] args){
        MissionOutput.output(ParsingRunner.doParse(UserChoice.scan()));
    }
}
