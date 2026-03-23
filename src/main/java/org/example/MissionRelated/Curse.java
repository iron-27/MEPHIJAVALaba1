package org.example.MissionRelated;

public class Curse {
    String name;
    String threatLevel;

    public String getThreatLevel() {
        return threatLevel;
    }

    public void setThreatLevel(String threatLevel) {
        this.threatLevel = threatLevel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "--- Curse ---" +
                "\n - Название: " + name +
                "\n - threatLevel: " + threatLevel + "\n";
    }
}
