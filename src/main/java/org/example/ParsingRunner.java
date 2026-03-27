package org.example;

import org.example.MissionRelated.Mission;
import tools.jackson.core.exc.JacksonIOException;
import tools.jackson.core.exc.StreamReadException;

import java.io.File;
import java.io.IOException;

public class ParsingRunner {
    static ParserTXT parserTXT = new ParserTXT();
    static ParserXML parserXML = new ParserXML();
    static ParserJson parserJson = new ParserJson();

    public static Mission doParse(File file)
    {
        try {
            return  parserXML.parse(file);
        }
        catch (JacksonIOException e) {
            System.out.println("Отстутствие указанного файла");
        }
        catch (Exception e)
        {
            try {
                return parserJson.parse(file);
            }
            catch (Exception exception)
            {
               try {
                   return parserTXT.parse(file);
               }
               catch (IOException ex) {
                   System.out.println("Отстутствие указанного файла");
               }
               catch (Exception exx)
               {
                   System.out.println("Вы ввели файл неверного формата");
               }
            }
        }
        System.exit(100);
        return null;
    }
}
