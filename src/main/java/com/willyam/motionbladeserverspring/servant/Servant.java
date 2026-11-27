package com.willyam.motionbladeserverspring.servant;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Random;

public class Servant {
    String name;
    Attributes attributes;
    Weapon weapon;
    ArmorType armor;
    int specialPoints;
    int movementPoints;
    private final Random dice;
    Servant(String name){
        this.name = name;
        this.attributes = new Attributes(0,0,0,0);
        this.weapon = Weapon.UNARMED;
        this.armor = ArmorType.CLOTH;
        this.dice = new Random();

    }

    AttackResult attack(Servant target){
        int attackAttemptValue = this.getAttackAttempt(), defenseAttemptValue = target.getDefenseToAttackAttempt();
        DefenseMethod defenseMethod = target.getDefenseMethod();
        AttackAttemptResult attackAttemptResult = this.attackAttempt(target, this.getAttackAttempt(),
                target.getDefenseToAttackAttempt(), defenseMethod);
        return new AttackResult(attackAttemptResult, target.getD);
    }


    private AttackAttemptResult attackAttempt(Servant target, int attackerAttackAttemptValue, int targetDefenseAttemptValue, DefenseMethod defenseMethod) {
        if (targetDefenseAttemptValue >= attackerAttackAttemptValue && attackerAttackAttemptValue*2 <= targetDefenseAttemptValue){
            return switch (this.getDefenseMethod()){
                case BLOCK -> AttackAttemptResult.CRITICAL_BLOCK;
                case DODGE -> AttackAttemptResult.CRITICAL_MISS;
                default -> throw new IllegalStateException("Unexpected value: " + this.getDefenseMethod());
            };
        }
        if (targetDefenseAttemptValue >= attackerAttackAttemptValue){
            return switch (this.getDefenseMethod()){
                case BLOCK -> AttackAttemptResult.BLOCK;
                case DODGE -> AttackAttemptResult.MISS;
                default -> throw new IllegalStateException("Unexpected value: " + this.getDefenseMethod());
            };
        }
        return AttackAttemptResult.HIT;
    }

    private int getAttackAttempt(){
        return this.attributes.agility + this.dice.nextInt(20);
    }

    private int getDefenseToAttackAttempt(){
        if (this.attributes.agility >= this.attributes.technique) return this.attributes.agility + this.dice.nextInt(20);
        return this.attributes.technique + this.dice.nextInt(20);
    }

    DefenseMethod getDefenseMethod(){
        if (this.attributes.agility > this.attributes.technique) return DefenseMethod.DODGE;
        return DefenseMethod.BLOCK;
    }
}

class Attributes{
    int fortitude;
    int strength;
    int technique;
    int agility;

    Attributes(int fortitude, int strength, int technique, int agility){
        this.fortitude = fortitude;
        this.strength = strength;
        this.technique = technique;
        this.agility = agility;
    }
}

enum WeaponType {
    UNARMED,
    DAGGER,
    GLADIUS,
    FALCHION,
    AAA,
    MACE,
    SWORD,
    HAMMER,
    AXE

}

enum Grip {
    ONE_HANDED,
    TWO_HANDED,
    POLEARM
}

class Weapon{
    WeaponType weaponType;
    Grip grip;
    DamageType damageType;
    HashMap<ArmorType, Integer> damageAgainst;
    Weapon(WeaponType weaponType){
        this.damageAgainst = new HashMap<>();
        switch (weaponType) {
            case UNARMED:
                this.damageAgainst.put(ArmorType.CLOTH, 0);

        }
        }
    }
        }

enum ArmorType{
    CLOTH,
    LEATHER,
    CHAINMAIL,
    PLATE,
    PLATE_AND_MAIL
}

enum AttackAttemptResult {
    HIT,
    CRITICAL_BLOCK,
    CRITICAL_MISS,
    BLOCK,
    MISS,
}

enum DefenseMethod{
    BLOCK,
    DODGE
}

class AttackResult{
    DefenseMethod defenseMethod;
    AttackAttemptResult attackAttemptResult;

    AttackResult(AttackAttemptResult attackAttemptResult, DefenseMethod defenseMethod){
        this.defenseMethod = defenseMethod;
        this.attackAttemptResult = attackAttemptResult;
    }
}
@Setter
class AttackCommand {
    String attackerName;
    String targetName;
    int attackAttemptValue;
    int defenseAttemptValue;
    DefenseMethod defenseMethod;
    AttackAttemptResult attackAttemptResult;
    int attackStrength;
    int defenseStrength;
    DamageType weaponDamageType;
    ArmorType armorType;

    int damage;


    AttackCommand(String attackerName, String targetName){
        this.attackerName = attackerName; this.targetName = targetName;
    }
}

enum DamageType{
    Blunt,
    CUT,
    PIERCE
}
