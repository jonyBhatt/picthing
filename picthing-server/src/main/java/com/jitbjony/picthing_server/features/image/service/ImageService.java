package com.jitbjony.picthing_server.features.image.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.jitbjony.picthing_server.features.image.StorageResult;
import com.jitbjony.picthing_server.features.image.domain.entities.Image;
import com.jitbjony.picthing_server.features.image.domain.entities.TagEntity;
import com.jitbjony.picthing_server.features.image.domain.responses.ImageResponse;
import com.jitbjony.picthing_server.features.image.repositories.ImageRepositories;
import com.jitbjony.picthing_server.features.image.repositories.TagRepository;
import com.jitbjony.picthing_server.features.users.domain.entities.User;
import com.jitbjony.picthing_server.features.users.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ImageService {
    private final ImageRepositories imageRepository;
    private final TagRepository tagRepository;
    private final UserRepository userRepository;
    private final FileStorage fileStorage;

    private static final List<String> ALLOWED_MIME_TYPES = List.of("image/jpeg", "image/png", "image/webp");

    private void validateFile(MultipartFile file) {
        if (file.isEmpty())
            throw new RuntimeException("File is empty");

        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_MIME_TYPES.contains(contentType)) {
            throw new RuntimeException("Invalid file type. Only JPG, PNG, and WEBP are allowed.");
        }
    }

    public ImageResponse upload(MultipartFile file, String tagName, String email) {
        validateFile(file);

        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        var tag = tagRepository.findByName(tagName).orElseGet(() -> {
            TagEntity newTag = new TagEntity();
            newTag.setName(tagName);
            return tagRepository.save(newTag);
        });

        StorageResult storageResult = fileStorage.store(file);

        Image imgae = Image.builder()
                .fileName(file.getOriginalFilename())
                .storedName(storageResult.storedName())
                .publicUrl(storageResult.publicUrl())
                .contentType(file.getContentType())
                .fileSize(file.getSize())
                .owner(user)
                .tag(tag)
                .build();

        var savedImage = imageRepository.save(imgae);

        return new ImageResponse(
                savedImage.getId(),
                savedImage.getFileName(),
                savedImage.getPublicUrl(),
                tag.getName(),
                savedImage.getFileSize());
    }
}
