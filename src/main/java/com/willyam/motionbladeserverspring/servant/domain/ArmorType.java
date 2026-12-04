package com.willyam.motionbladeserverspring.servant.domain;

public enum ArmorType{
    CLOTH(0),
    LEATHER(0),
    CHAINMAIL(0),
    PLATE(0);

    private final int buff;

    ArmorType(int buff){
        this.buff = buff;
    }
}