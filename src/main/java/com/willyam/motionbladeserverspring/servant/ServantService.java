package com.willyam.motionbladeserverspring.servant;

import com.willyam.motionbladeserverspring.servant.domain.*;
import com.willyam.motionbladeserverspring.servant.dto.*;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ServantService {

    private final ServantRepository servantRepository;

    ServantService(ServantRepository servantRepository){this.servantRepository = servantRepository;}

    public CreateServantResponse createServant(CreateServantRequest request){
        Servant createdServant = new Servant(request.name(), request.fatherProfession(),
                request.profession(), request.weaponType(), request.armorType());
        this.servantRepository.save(createdServant);
        return new CreateServantResponse(createdServant.getId(), createdServant.getName(),
                createdServant.getFatherProfession(), createdServant.getProfession(),
                createdServant.getArmorType(), createdServant.getWeaponType());
    }

    public GetServantResponse getServant(UUID id){
        // TODO
        //mock
        return new GetServantResponse("A", Profession.BARBARIAN, Profession.BARBARIAN,
                new Attributes(0,0,0,0), WeaponType.SWORD, ArmorType.CLOTH);
    }

    public UpdateServantResponse updateServant(UUID id, UpdateServantRequest request){
        // TODO SERVANT REPO
        // REPO
        return new UpdateServantResponse("", Profession.BARBARIAN, Profession.BARBARIAN,
                new Attributes(0,0,0,0),  WeaponType.SWORD, ArmorType.CLOTH,
                0, 0);
    }

    public DeleteServantResponse deleteServant(UUID id){
        return new DeleteServantResponse("", id);
    }
}
