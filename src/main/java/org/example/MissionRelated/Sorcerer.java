package org.example.MissionRelated;

public class Sorcerer {
    String name;
    String rank;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public String toString()
    {
        return " - name: " + name + "\n" + " - rank: " + rank + "\n";
    }
}
