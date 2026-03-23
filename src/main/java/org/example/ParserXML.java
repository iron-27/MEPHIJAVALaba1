package org.example;

import org.example.MissionRelated.Mission;
import tools.jackson.dataformat.xml.XmlMapper;

import java.io.File;

public class ParserXML extends Parser{
    @Override
    public Mission parse(File file) {
        XmlMapper mapper = new XmlMapper();
        return mapper.readValue(file, Mission.class);
    }
}