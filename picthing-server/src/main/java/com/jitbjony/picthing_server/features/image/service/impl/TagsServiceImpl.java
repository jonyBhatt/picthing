package com.jitbjony.picthing_server.features.image.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jitbjony.picthing_server.features.image.domain.entities.TagEntity;
import com.jitbjony.picthing_server.features.image.domain.responses.TagsResponse;
import com.jitbjony.picthing_server.features.image.repositories.TagRepository;
import com.jitbjony.picthing_server.features.image.service.TagsService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TagsServiceImpl implements TagsService {

    private final TagRepository tagRepository;

    @Override
    public List<TagsResponse> listTags() {
        List<TagEntity> tags = tagRepository.findAll();

        return tags.stream().map(tag -> new TagsResponse(
                tag.getId(),
                tag.getName(),
                tag.getImages() != null ? tag.getImages().size() : 0))
                .toList();

    }

}
