package com.jitbjony.picthing_server.features.image.service;

import java.util.List;

import com.jitbjony.picthing_server.features.image.domain.responses.TagsResponse;

public interface TagsService {
    List<TagsResponse> listTags();
}
