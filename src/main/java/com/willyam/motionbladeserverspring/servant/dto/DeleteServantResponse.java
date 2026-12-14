package com.willyam.motionbladeserverspring.servant.dto;

import java.util.UUID;

public record DeleteServantResponse(
    String servantName,
    UUID id
) {
}
