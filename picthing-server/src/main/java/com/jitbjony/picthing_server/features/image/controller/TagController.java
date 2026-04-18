package com.jitbjony.picthing_server.features.image.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jitbjony.picthing_server.features.image.domain.responses.TagsResponse;
import com.jitbjony.picthing_server.features.image.service.TagsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagsService tagsService;

    @GetMapping("/")
    public ResponseEntity<List<TagsResponse>> listTags() {

        return ResponseEntity.ok(tagsService.listTags());
    }

}
