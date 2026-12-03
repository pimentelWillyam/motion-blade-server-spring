package com.willyam.motionbladeserverspring.servant.api.dto;

import com.willyam.motionbladeserverspring.servant.domain.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CreateServantRequest(
        String name,
        Profession fatherProfession,
        Profession profession,
        Attributes attributes,
        WeaponType weaponType,
        ArmorType armorType
) {}
