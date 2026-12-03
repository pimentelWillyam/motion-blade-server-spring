package com.willyam.motionbladeserverspring.servant.api.dto;

import com.willyam.motionbladeserverspring.servant.domain.ArmorType;
import com.willyam.motionbladeserverspring.servant.domain.Attributes;
import com.willyam.motionbladeserverspring.servant.domain.Profession;
import com.willyam.motionbladeserverspring.servant.domain.WeaponType;

public record UpdateServantRequest(
    String name,
    Profession fatherProfession,
    Profession profession,
    ArmorType armorType,
    WeaponType weaponType,
    Attributes attributes,
    int specialPoints,
    int movementPoints
) {}
