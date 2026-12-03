package com.willyam.motionbladeserverspring.servant.api.dto;

import java.util.UUID;

public record DeleteServantResponse(
    String servantName,
    UUID id
) {
}
