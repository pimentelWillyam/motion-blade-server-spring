package com.willyam.motionbladeserverspring.servant.api.dto;

import com.willyam.motionbladeserverspring.servant.domain.ArmorType;
import com.willyam.motionbladeserverspring.servant.domain.Attributes;
import com.willyam.motionbladeserverspring.servant.domain.Profession;
import com.willyam.motionbladeserverspring.servant.domain.WeaponType;

import java.util.UUID;

public record CreateServantResponse(
        UUID id,
        String name,
        Profession fatherProfession,
        Profession profession,
        ArmorType armorType,
        WeaponType weaponType,
        Attributes attributes,
        int specialPoints,
        int movementPoints
) {}
