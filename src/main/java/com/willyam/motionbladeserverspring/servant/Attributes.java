package com.willyam.motionbladeserverspring.servant;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
class Attributes{
    private int fortitude;
    private int strength;
    private int technique;
    private int agility;

    Attributes(int fortitude, int strength, int technique, int agility){
        this.fortitude = fortitude;
        this.strength = strength;
        this.technique = technique;
        this.agility = agility;
    }
    void add(AttributeType attributeType, int value){
        switch (attributeType){
            case FORTITUDE -> this.fortitude += value;
            case STRENGTH -> this.strength += value;
            case TECHNIQUE -> this.technique += value;
            case AGILITY -> this.agility += value;
            default -> throw new Error("INVALID ATTRIBUTE TYPE");
        }
    }

    int remove(AttributeType attributeType, int value){
        switch (attributeType){
            case FORTITUDE -> this.fortitude -= value; return
            case STRENGTH -> this.strength -= value;
            case TECHNIQUE -> this.technique -= value;
            case AGILITY -> this.agility -= value;
            default -> throw new Error("INVALID ATTRIBUTE TYPE");
        }
    }

    int getSum(){
        return this.fortitude + this.strength + this.technique + this.agility;
    }

    void setAllNegative(){
        this.fortitude = -1; this.strength = -1; this.technique = -1; this.agility = -1;
    }
}

