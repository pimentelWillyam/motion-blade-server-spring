package com.willyam.motionbladeserverspring.servant;

import lombok.Getter;
import lombok.Setter;

@Getter
class Armor {
    private final ArmorType armorType;
    private final int attackAttemptBuff;
    private final int defenseAttemptBuff;
    private final int movementBuff;


    Armor(ArmorType armorType){
        this.armorType = armorType;
        switch (armorType){
            case CLOTH:
                this.attackAttemptBuff = 0;
                this.defenseAttemptBuff = 0;
                this.movementBuff = 0;
                return;
            case LEATHER:
                this.attackAttemptBuff = -1;
                this.defenseAttemptBuff = -1;
                this.movementBuff = -1;
                return;
            case CHAINMAIL:
                this.attackAttemptBuff = -2;
                this.defenseAttemptBuff = -2;
                this.movementBuff = -2;
                return;
            case PLATE:
                this.attackAttemptBuff = -3;
                this.defenseAttemptBuff = -3;
                this.movementBuff = -3;
                return;
            default:
                throw new Exception("INVALID ARMOR TYPE")
        }
    }

}
