package org.example.MissionRelated;

import org.example.Technique;

import java.util.ArrayList;
import java.util.Date;

public class Mission {
    String missionId;
    Date date;
    String location;
    String outcome;
    int damageCost;

    Curse curse;

    public Curse getCurse() {
        return curse;
    }

    public void setCurse(Curse curse) {
        this.curse = curse;
    }

    public ArrayList<Sorcerer> getSorcerers() {
        return sorcerers;
    }

    public void setSorcerers(ArrayList<Sorcerer> sorcerers) {
        this.sorcerers = sorcerers;
    }

    public ArrayList<Technique> getTechniques() {
        return techniques;
    }

    public void setTechniques(ArrayList<Technique> techniques) {
        this.techniques = techniques;
    }

    ArrayList<Sorcerer> sorcerers;
    ArrayList<Technique> techniques;


    public String getMissionId() {
        return missionId;
    }

    public void setMissionId(String missionId) {
        this.missionId = missionId;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public int getDamageCost() {
        return damageCost;
    }

    public void setDamageCost(int damageCost) {
        this.damageCost = damageCost;
    }

    @Override
    public String toString() {
        return "Mission ID: " + missionId + ", Date: " + date +
                ", Location: " + location + ", Outcome: " + outcome +
                ", Damage Cost: " + damageCost + "\n\n"
                + sorcerers + "\n\n\n"
                + techniques;
    }

}
