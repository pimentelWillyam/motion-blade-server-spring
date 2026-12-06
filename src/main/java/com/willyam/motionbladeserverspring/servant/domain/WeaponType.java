package com.willyam.motionbladeserverspring.servant.domain;

import lombok.Getter;

import java.util.HashMap;

@Getter
public enum WeaponType {
    UNARMED(Grip.ONE_HANDED, DamageType.BLUNT,0, 0, 0, 0,
            0, 0, 0, 0),
    DAGGER(Grip.ONE_HANDED, DamageType.CUT, 0, 0, 0, 0,
            0, 0, 0, 0),
    SWORD(Grip.ONE_HANDED, DamageType.CUT, 0, 0, 0, 0,
            0, 0, 0, 0),
    CLUB(Grip.ONE_HANDED, DamageType.BLUNT, 0, 0, 0, 0,
            0, 0, 0, 0),
    MORNINGSTAR(Grip.ONE_HANDED, DamageType.PIERCE, 0, 0, 0, 0,
            0, 0, 0, 0),
    AXE(Grip.TWO_HANDED, DamageType.CUT, 0, 0, 0, 0,
            0, 0, 0, 0),
    SPEAR(Grip.POLEARM,  DamageType.PIERCE, 0, 0, 0, 0,
            0, 0, 0, 0);

    private final Grip grip;
    private final DamageType damageType;
    private final int attackAttemptBuff;
    private final int defenseAttemptBuff;
    private final int movementBuff;
    private final int reach;
    private final HashMap<ArmorType, Integer> damageAgainst = new HashMap<>();
    WeaponType(Grip grip, DamageType damageType, int attackAttemptBuff, int defenseAttemptBuff, int movementBuff,
               int reach, int cloth, int leather, int chainmail, int plate) {
        this.grip = grip;
        this.damageType = damageType;
        this.attackAttemptBuff = attackAttemptBuff;
        this.defenseAttemptBuff = defenseAttemptBuff;
        this.movementBuff = movementBuff;
        this.reach = reach;
        this.damageAgainst.put(ArmorType.CLOTH, cloth);
        this.damageAgainst.put(ArmorType.LEATHER, leather);
        this.damageAgainst.put(ArmorType.CHAINMAIL, chainmail);
        this.damageAgainst.put(ArmorType.PLATE, plate);

    }

}
