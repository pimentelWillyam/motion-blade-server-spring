package com.willyam.motionbladeserverspring.servant.domain;

import lombok.Getter;

import java.util.HashMap;

@Getter
public class WeaponOld {
    private final WeaponType weaponType;
    private final Grip grip;
    private final DamageType damageType;
    private final int attackAttemptBuff;
    private final int defenseAttemptBuff;
    private final int movementBuff;
    private final int reach;
    HashMap<ArmorType, Integer> damageAgainst;
    WeaponOld(WeaponType weaponType){
        this.damageAgainst = new HashMap<>();
        switch (weaponType) {
            case UNARMED:
                this.weaponType = WeaponType.UNARMED;
                this.grip = Grip.UNARMED;
                this.damageType = DamageType.BLUNT;
                this.attackAttemptBuff = 2;
                this.defenseAttemptBuff = -5;
                this.movementBuff = 0;
                this.reach = 0;
                this.damageAgainst.put(ArmorType.CLOTH, 2);
                this.damageAgainst.put(ArmorType.LEATHER, 0);
                this.damageAgainst.put(ArmorType.CHAINMAIL, -6);
                this.damageAgainst.put(ArmorType.PLATE, -10);
                return;

            case DAGGER:
                this.weaponType = WeaponType.DAGGER;
                this.grip = Grip.ONE_HANDED;
                this.damageType = DamageType.PIERCE;
                this.attackAttemptBuff = 3;
                this.defenseAttemptBuff = -3;
                this.movementBuff = 0;
                this.reach = 0;
                this.damageAgainst.put(ArmorType.CLOTH, 5);
                this.damageAgainst.put(ArmorType.LEATHER, 3);
                this.damageAgainst.put(ArmorType.CHAINMAIL, -1);
                this.damageAgainst.put(ArmorType.PLATE, -7);
                return;

            case SWORD:
                this.weaponType = WeaponType.SWORD;
                this.grip = Grip.ONE_HANDED;
                this.damageType = DamageType.CUT;
                this.attackAttemptBuff = 0;
                this.defenseAttemptBuff = 0;
                this.movementBuff = 0;
                this.reach = 0;
                this.damageAgainst.put(ArmorType.CLOTH, 5);
                this.damageAgainst.put(ArmorType.LEATHER, 4);
                this.damageAgainst.put(ArmorType.CHAINMAIL, -3);
                this.damageAgainst.put(ArmorType.PLATE, -9);
                return;

            case CLUB:
                this.weaponType = WeaponType.CLUB;
                this.grip = Grip.ONE_HANDED;
                this.damageType = DamageType.BLUNT;
                this.attackAttemptBuff = 0;
                this.defenseAttemptBuff = 0;
                this.movementBuff = -2;
                this.reach = 0;
                this.damageAgainst.put(ArmorType.CLOTH, 3);
                this.damageAgainst.put(ArmorType.LEATHER, 1);
                this.damageAgainst.put(ArmorType.CHAINMAIL, 0);
                this.damageAgainst.put(ArmorType.PLATE,1);
                return;

            case MORNINGSTAR:
                this.weaponType = WeaponType.MORNINGSTAR;
                this.grip = Grip.ONE_HANDED;
                this.damageType = DamageType.PIERCE;
                this.attackAttemptBuff = 0;
                this.defenseAttemptBuff = 0;
                this.movementBuff = 0;
                this.reach = 0;
                this.damageAgainst.put(ArmorType.CLOTH, 5);
                this.damageAgainst.put(ArmorType.LEATHER, 4);
                this.damageAgainst.put(ArmorType.CHAINMAIL, 3);
                this.damageAgainst.put(ArmorType.PLATE, 1);
                return;

            case AXE:
                this.weaponType = WeaponType.AXE;
                this.grip = Grip.TWO_HANDED;
                this.damageType = DamageType.CUT;
                this.attackAttemptBuff = 0;
                this.defenseAttemptBuff = 0;
                this.movementBuff = -2;
                this.reach = 0;
                this.damageAgainst.put(ArmorType.CLOTH, 7);
                this.damageAgainst.put(ArmorType.LEATHER, 6);
                this.damageAgainst.put(ArmorType.CHAINMAIL, -1);
                this.damageAgainst.put(ArmorType.PLATE, -1);
                return;

            case SPEAR:
                this.weaponType = WeaponType.SPEAR;
                this.grip = Grip.POLEARM;
                this.damageType = DamageType.PIERCE;
                this.attackAttemptBuff = 3;
                this.defenseAttemptBuff = -3;
                this.movementBuff = 0;
                this.reach = 0;
                this.damageAgainst.put(ArmorType.CLOTH, 7);
                this.damageAgainst.put(ArmorType.LEATHER, 6);
                this.damageAgainst.put(ArmorType.CHAINMAIL, -1);
                this.damageAgainst.put(ArmorType.PLATE, -6);
                return;

            default:
                throw new Error("ERROR: WRONG WEAPON TYPE");
        }
    }
}