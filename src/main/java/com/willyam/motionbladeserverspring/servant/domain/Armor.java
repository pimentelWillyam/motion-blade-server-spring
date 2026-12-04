package com.willyam.motionbladeserverspring.servant.domain;

import lombok.Getter;

@Getter
public class Armor {
    private final ArmorType armorType;
    private final int debuff;


    Armor(ArmorType armorType){
        this.armorType = armorType;
        switch (armorType){
            case CLOTH:
                this.debuff = 0;
                return;
            case LEATHER:
                this.debuff = -1;
                return;
            case CHAINMAIL:
                this.debuff = -2;
                return;
            case PLATE:
                this.debuff = -3;
                return;
            default:
                throw new Error("INVALID ARMOR TYPE");
        }
    }

}
