package org.example;

import tools.jackson.dataformat.xml.XmlMapper;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        XmlMapper mapper = new XmlMapper();

        Mission mission = mapper.readValue(new File("src/main/resources/Mission A.xml"), Mission.class);

        System.out.println(mission);

       }
}