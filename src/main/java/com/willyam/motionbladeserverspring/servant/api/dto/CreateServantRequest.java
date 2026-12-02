package com.willyam.motionbladeserverspring.servant.api.dto;

import com.willyam.motionbladeserverspring.servant.domain.*;

public record CreateServantRequest() {
    static String name;
    static Profession fatherProfession;
    static Profession profession;
    static Attributes attributes;
    static WeaponType weaponType;
    static ArmorType armorType;
}
