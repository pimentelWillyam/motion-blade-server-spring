package com.willyam.motionbladeserverspring.servant.api.dto;

import com.willyam.motionbladeserverspring.servant.domain.ArmorType;
import com.willyam.motionbladeserverspring.servant.domain.Attributes;
import com.willyam.motionbladeserverspring.servant.domain.Profession;
import com.willyam.motionbladeserverspring.servant.domain.WeaponType;

public record UpdateServantResponse(
        String name,
        Profession fatherProfession,
        Profession profession,
        Attributes attributes,
        WeaponType weaponType,
        ArmorType armorType,
        int movementPoints,
        int specialPoints
) {}
