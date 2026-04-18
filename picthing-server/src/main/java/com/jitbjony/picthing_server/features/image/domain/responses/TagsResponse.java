package com.jitbjony.picthing_server.features.image.domain.responses;

import java.util.UUID;

public record TagsResponse(
                UUID id,
                String name,
                long imageCount) {

}
