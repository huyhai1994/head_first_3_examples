package com.headfirst.chapter12;

import java.io.Serializable;
import java.util.List;

public class GameCharacter implements Serializable {
    int power;
    String type;
    List<String> weapons;

    public GameCharacter(int power, String type, List<String> weapons) {
        this.power = power;
        this.type = type;
        this.weapons = weapons;
    }


    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<String> getWeapons() {
        return weapons;
    }

    public void setWeapons(List<String> weapons) {
        this.weapons = weapons;
    }
}
