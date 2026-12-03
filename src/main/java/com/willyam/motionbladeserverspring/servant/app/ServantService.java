package com.willyam.motionbladeserverspring.servant.app;

import com.willyam.motionbladeserverspring.servant.api.dto.*;
import com.willyam.motionbladeserverspring.servant.domain.Servant;

import java.util.UUID;

public class ServantService {
    CreateServantResponse createServant(CreateServantRequest request){
        Servant createdServant = new Servant(request.name(), request.fatherProfession(),
                request.profession(), request.weaponType(), request.armorType());
        //TODO store servant on the db
        return new CreateServantResponse(createdServant.getId(), createdServant.getName(),
                createdServant.getFatherProfession(), createdServant.getProfession(),
                createdServant.getArmor().getArmorType(), createdServant.getWeapon().getWeaponType());
    }

    GetServantResponse getServant(UUID id){
        // TODO
        //mock
        GetServantResponse getServantResponse = new GetServantResponse("A", "A", "", "", "");
        return getServantResponse;
    }

    UpdateServantResponse updateServant(UUID id, UpdateServantRequest request){
        // TODO SERVANT REPO
        // REPO
        return new UpdateServantResponse()
    }
}
