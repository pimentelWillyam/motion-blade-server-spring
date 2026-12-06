package com.willyam.motionbladeserverspring.servant.api.controller;

import com.willyam.motionbladeserverspring.servant.api.dto.CreateServantRequest;
import com.willyam.motionbladeserverspring.servant.api.dto.CreateServantResponse;
import com.willyam.motionbladeserverspring.servant.app.ServantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

public class ServantController {
    //TODO
    private final ServantService servantService;

    ServantController(ServantService servantService){this.servantService = servantService;}


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    CreateServantResponse create(@Valid @RequestBody CreateServantRequest request){
        return this.servantService.createServant(request);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    GetServantResponse get(@PathVariable UUID id){
        return this.servantService.getServant(id);
    }

    @PatchMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    UpdateServantResponse update(@PathVariable UUID id, UpdateServantRequest request){
        return this.servantService.updateServant(id, request);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    DeleteServantResponse delete(@PathVariable UUID id){
        return this.servantService.deleteServant(id);
    }

}
