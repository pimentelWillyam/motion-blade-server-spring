package com.willyam.motionbladeserverspring.servant;
import java.util.Random;

public class Servant {
    private boolean isAlive;
    private String name;
    private Attributes attributes;
    private Weapon weapon;
    private Armor armor;
    private Profession fatherProfession;
    private Profession profession;
    private int specialPoints;
    private int movementPoints;
    private final Random dice;
    Servant(String name, Profession fatherProfession, Profession profession, WeaponType weaponType, ArmorType armorType){
        this.isAlive = true;
        this.name = name;
        this.fatherProfession = fatherProfession;
        this.profession = profession;
        this.attributes = new Attributes(0,0,0,0);
        switch (fatherProfession){
            case THIEF -> this.attributes.add(AttributeType.AGILITY, 2);
            case SOLIDER -> this.attributes.add(AttributeType.FORTITUDE, 2);
            case BARBARIAN -> this.attributes.add(AttributeType.STRENGTH, 2);
            case BLACKSMITH -> this.attributes.add(AttributeType.TECHNIQUE, 2);
            default -> throw new Error("INVALID FATHER PROFESSION");
        }
        switch (profession) {
            case THIEF -> this.attributes.add(AttributeType.AGILITY, 2);
            case SOLIDER -> this.attributes.add(AttributeType.FORTITUDE, 2);
            case BARBARIAN -> this.attributes.add(AttributeType.STRENGTH, 2);
            case BLACKSMITH -> this.attributes.add(AttributeType.TECHNIQUE, 2);
            default -> throw new Error("INVALID PROFESSION");
        }
        this.weapon = new Weapon(weaponType);
        this.armor = new Armor(armorType);
        this.dice = new Random();
    }

    AttackCommand attack(Servant target){
        AttackCommand attackCommand = new AttackCommand(this.name, target.name);
        attackCommand.setAttackAttemptValue(this.getAttackAttempt());
        attackCommand.setDefenseAttemptValue(target.getDefenseToAttackAttempt());
        attackCommand.setDefenseMethod(target.getDefenseMethod());
        attackCommand.setAttackAttemptResult(this.attackAttempt(target, attackCommand.getAttackAttemptValue(), attackCommand.getDefenseAttemptValue(), attackCommand.getDefenseMethod()));
        switch (attackCommand.getAttackAttemptResult()){
            case MISS, BLOCK:
                attackCommand.setTargetAlive(true);
                return attackCommand;

             case CRITICAL_BLOCK, CRITICAL_MISS:
                 attackCommand.setTargetAlive(true);
                 System.out.println("TODO");
                 return attackCommand;
             //TODO

            case HIT:
                attackCommand.set
                //TODO

        }
    }

    AttackResult attack(Servant target){
        int attackAttemptValue = this.getAttackAttempt(), defenseAttemptValue = target.getDefenseToAttackAttempt();
        DefenseMethod defenseMethod = target.getDefenseMethod();
        AttackAttemptResult attackAttemptResult = this.attackAttempt(target, this.getAttackAttempt(),
                target.getDefenseToAttackAttempt(), defenseMethod);
        return new AttackResult(attackAttemptResult, target.getDefenseMethod());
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
        return this.attributes.getAgility() + this.dice.nextInt(20);
    }

    private int getDefenseToAttackAttempt(){
        if (this.attributes.getAgility() >= this.attributes.getTechnique()) return this.attributes.getAgility() + this.dice.nextInt(20);
        return this.attributes.getTechnique() + this.dice.nextInt(20);
    }

    DefenseMethod getDefenseMethod(){
        if (this.attributes.getAgility() > this.attributes.getTechnique()) return DefenseMethod.DODGE;
        return DefenseMethod.BLOCK;
    }
}















