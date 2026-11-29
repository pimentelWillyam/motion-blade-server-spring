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
}

