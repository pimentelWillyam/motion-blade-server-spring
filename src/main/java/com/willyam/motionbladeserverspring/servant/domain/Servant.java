package com.willyam.motionbladeserverspring.servant.domain;
import java.util.Random;

public class Servant {
    private boolean isAlive;
    private final String name;
    private final Attributes attributes;
    private final Weapon weapon;
    private final Armor armor;
    private final Profession fatherProfession;
    private final Profession profession;
    private int specialPoints;
    private int movementPoints;
    private final Random dice;

    public Servant(String name, Profession fatherProfession, Profession profession, WeaponType weaponType, ArmorType armorType){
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

    private int getAttackAttempt(){
        return this.attributes.getAgility() + this.dice.nextInt(20);
    }

    DefenseMethod getDefenseMethod(){
        if (this.attributes.getAgility() > this.attributes.getTechnique()) return DefenseMethod.DODGE;
        return DefenseMethod.BLOCK;
    }


    private int getDefenseToAttackAttempt(DefenseMethod defenseMethod){
        switch (defenseMethod){
            case DODGE -> {
                return this.attributes.getAgility() + this.dice.nextInt(20);
            }
            case BLOCK -> {
                return this.attributes.getTechnique() + this.dice.nextInt(20);
            }
            default -> throw new Error("INVALID DEFENSE METHOD");
        }
    }

    private AttackAttemptResult attackAttempt(Servant target, int attackerAttackAttemptValue, int targetDefenseAttemptValue, DefenseMethod defenseMethod) {
        if (targetDefenseAttemptValue >= attackerAttackAttemptValue && attackerAttackAttemptValue*2 <= targetDefenseAttemptValue){
            return switch (target.getDefenseMethod()){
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

    public AttackCommand attack(Servant target){
        AttackCommand attackCommand = new AttackCommand(this.name, target.name);
        attackCommand.setAttackAttemptValue(this.getAttackAttempt());
        attackCommand.setDefenseMethod(target.getDefenseMethod());
        attackCommand.setDefenseAttemptValue(target.getDefenseToAttackAttempt(attackCommand.getDefenseMethod()));
        attackCommand.setDefenseMethod(target.getDefenseMethod());
        attackCommand.setAttackAttemptResult(this.attackAttempt(target, attackCommand.getAttackAttemptValue(), attackCommand.getDefenseAttemptValue(), attackCommand.getDefenseMethod()));
        switch (attackCommand.getAttackAttemptResult()) {
            case MISS, BLOCK:
                attackCommand.setTargetAlive(true);
                return attackCommand;

            case CRITICAL_BLOCK, CRITICAL_MISS:
                //TODO
                attackCommand.setTargetAlive(true);
                return attackCommand;

            case HIT:
                attackCommand.setWeaponDamageType(this.weapon.getDamageType());
                attackCommand.setTargetArmorType(target.armor.getArmorType());
                attackCommand.setAttackStrength(this.getAttackStrength(attackCommand.getTargetArmorType()));
                attackCommand.setDefenseStrength(target.getDefenseStrength());
                attackCommand.setDamage(attackCommand.getAttackStrength() - attackCommand.getDefenseStrength());
                target.takeDamage(attackCommand.getDamage());
                attackCommand.setTargetAlive(target.isAlive);
                return attackCommand;
            //TODO CRITICAL HIT DAMAGE

            default:
                throw new Error("INVALID ATTACK ATTEMPT");
        }
    }


    private int getAttackStrength(ArmorType armorType){
            return this.attributes.getStrength() + this.dice.nextInt(10) + weapon.damageAgainst.get(armorType);
    }

    private int getDefenseStrength() {
        return this.attributes.getFortitude() + this.dice.nextInt(10);
    }

    void takeDamage(int damage){
        if (damage >= this.attributes.getSum()) this.attributes.setAllNegative(); this.isAlive = false;

        int fortitude = this.attributes.getFortitude(), strength = this.attributes.getStrength(), technique = this.attributes.getTechnique(), agility = this.attributes.getAgility();

        if (fortitude > 0 && fortitude >= damage) {
            this.attributes.remove(AttributeType.FORTITUDE, damage);
            return;
        }
        if (strength > 0 && strength >= damage) {
            this.attributes.remove(AttributeType.STRENGTH, damage);
            return;
        }
        if (technique > 0 && technique >= damage) {
            this.attributes.remove(AttributeType.TECHNIQUE, damage);
            return;
        }
        if (agility >0 && agility >= damage) {
            this.attributes.remove(AttributeType.AGILITY, damage);
            return;
        }

        if (fortitude > 0) this.attributes.remove(AttributeType.FORTITUDE, damage); damage -= fortitude;
        if (strength > 0) this.attributes.remove(AttributeType.STRENGTH, damage); damage -= strength;
        if (technique > 0) this.attributes.remove(AttributeType.TECHNIQUE, damage); damage-= technique;
        if (agility > 0) this.attributes.remove(AttributeType.AGILITY, damage); damage -= agility;

    }

}















