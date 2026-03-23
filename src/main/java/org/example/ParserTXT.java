package org.example;

import org.example.MissionRelated.Curse;
import org.example.MissionRelated.Mission;
import org.example.MissionRelated.Sorcerer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class ParserTXT extends Parser{

    @Override
    public Mission parse(File file) throws IOException {

        List<String> lines = Files.readAllLines(file.toPath());
        Mission newMission = new Mission();

        ArrayList<Sorcerer> sorc = new ArrayList<Sorcerer>();
        ArrayList<Technique> tech = new ArrayList<Technique>();
        Curse curse = new Curse();

        int tech_cnt = 0, sorc_cnt = 0;

        for (String x : lines) {
            String source = !x.isEmpty() ? x.substring(0, x.indexOf(":")) : "Skip:";
            String value = !x.isEmpty() ? x.substring(x.indexOf(":") + 2) : "Skip:";

            if (source.startsWith("technique")) tech_cnt++;
            if (source.startsWith("sorcerer")) sorc_cnt++;

            switch (source) {
                case "missionId" -> newMission.setMissionId(value);
                case "date" -> newMission.setDate(Date.valueOf(value));
                case "location" -> newMission.setLocation(value);
                case "outcome" -> newMission.setOutcome(value);
                case "damageCost" -> newMission.setDamageCost(Integer.parseInt(value));
                case "curse.name" -> curse.setName(value);
                case "curse.threatLevel" -> curse.setThreatLevel(value);
                case "note" -> newMission.setComment(value);
            }
        }

        newMission.setCurse(curse);

        for (int y = 0; y < tech_cnt * 0.25 ; y++) tech.add(new Technique());
        for (int y = 0; y < sorc_cnt * 0.5 ; y++) sorc.add(new Sorcerer());

        for (String x : lines)
        {
            int index;
            String type;
            String value;

            if (x.startsWith("technique"))
            {
                index = Integer.parseInt(x.substring(x.indexOf("[")+1, x.indexOf("]")));
                type = x.substring(x.indexOf(".")+1, x.indexOf(":"));
                value = x.substring(x.indexOf(":") + 2);

                switch (type)
                {
                    case "name" -> tech.get(index).setName(value);
                    case "type" -> tech.get(index).setType(value);
                    case "owner" -> tech.get(index).setOwner(value);
                    case "damage" -> tech.get(index).setDamage(Integer.parseInt(value));
                }
            }

            if (x.startsWith("sorc"))
            {
                index = Integer.parseInt(x.substring(x.indexOf("[")+1, x.indexOf("]")));
                type = x.substring(x.indexOf(".")+1, x.indexOf(":"));
                value = x.substring(x.indexOf(":") + 2);

                switch (type)
                {
                    case "name" -> sorc.get(index).setName(value);
                    case "rank" -> sorc.get(index).setRank(value);
                }
            }
        }

        newMission.setSorcerers(sorc);
        newMission.setTechniques(tech);

        return newMission;
    }
}
