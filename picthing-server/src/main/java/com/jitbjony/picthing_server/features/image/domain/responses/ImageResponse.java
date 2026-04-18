package com.jitbjony.picthing_server.features.image.domain.responses;

import java.util.UUID;

public record ImageResponse(
                UUID id,
                String fileName,
                String publicUrl,
                String tag,
                long size) {

}
