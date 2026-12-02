package com.willyam.motionbladeserverspring.servant.api.dto;

import com.willyam.motionbladeserverspring.servant.domain.ArmorType;
import com.willyam.motionbladeserverspring.servant.domain.Attributes;
import com.willyam.motionbladeserverspring.servant.domain.Profession;
import com.willyam.motionbladeserverspring.servant.domain.WeaponType;

import java.util.UUID;

public record CreateServantResponse() {
    static UUID id;
    static String name;
    static Profession fatherProfession;
    static Profession profession;
    static ArmorType armorType;
    static WeaponType weaponType;
    static Attributes attributes;

}
