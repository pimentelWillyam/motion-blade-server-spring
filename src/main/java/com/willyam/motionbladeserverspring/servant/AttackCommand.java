package com.willyam.motionbladeserverspring.servant;

import lombok.Setter;

@Setter
class AttackCommand {
    private final String attackerName;
    private final String targetName;
    private int attackAttemptValue;
    private int defenseAttemptValue;
    private DefenseMethod defenseMethod;
    private AttackAttemptResult attackAttemptResult;
    private int attackStrength;
    private int defenseStrength;
    private DamageType weaponDamageType;
    private ArmorType armorType;

    int damage;


    AttackCommand(String attackerName, String targetName){
        this.attackerName = attackerName; this.targetName = targetName;
    }
}