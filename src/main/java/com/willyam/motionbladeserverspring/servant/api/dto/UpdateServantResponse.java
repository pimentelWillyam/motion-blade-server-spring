package com.willyam.motionbladeserverspring.servant.api.dto;

import com.willyam.motionbladeserverspring.servant.domain.ArmorType;
import com.willyam.motionbladeserverspring.servant.domain.Attributes;
import com.willyam.motionbladeserverspring.servant.domain.Profession;
import com.willyam.motionbladeserverspring.servant.domain.WeaponType;

public record UpdateServantResponse() {
    static String name;
    static Profession fatherProfession;
    static Profession profession;
    static Attributes attributes;
    static WeaponType weaponType;
    static ArmorType armorType;
}
