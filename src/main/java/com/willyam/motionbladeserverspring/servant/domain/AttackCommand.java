package com.willyam.motionbladeserverspring.servant.domain;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AttackCommand {
    private final String attackerName;
    private final String targetName;
    private int attackAttemptValue;
    private int defenseAttemptValue;
    private DefenseMethod defenseMethod;
    private AttackAttemptResult attackAttemptResult;
    private int attackStrength;
    private int defenseStrength;
    private DamageType weaponDamageType;
    private ArmorType targetArmorType;
    private int damage;
    private boolean isTargetAlive;

    AttackCommand(String attackerName, String targetName){
        this.attackerName = attackerName; this.targetName = targetName;
    }
}