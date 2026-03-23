package org.example;

import org.example.MissionRelated.Mission;
import tools.jackson.databind.ObjectMapper;

import java.io.File;

public class ParserJson extends Parser{
    @Override
    public Mission parse(File file) {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(file, Mission.class);
    }
}
