package com.jitbjony.picthing_server.features.image.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.jitbjony.picthing_server.features.image.StorageResult;

import jakarta.annotation.PostConstruct;

@Service
public class FileStorage {
    private final Path rootLocation;
    private final String basePublicUrl = "/api/v1/images/view/";

    public FileStorage(@Value("${app.upload.dir:uploads}") String uploadDir) {
        this.rootLocation = Paths.get(uploadDir);
    }

    // create upload directory if not exists
    @PostConstruct
    public void init() {
        try {
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize storage location", e);
        }
    }

    public StorageResult store(MultipartFile file) {
        try {
            if (file.isEmpty()) {
                throw new RuntimeException("Failed to store empty file.");
            }

            // 1. Generate unique name (Edge Case: Collision Prevention)
            String extension = getFileExtension(file.getOriginalFilename());
            String storedName = UUID.randomUUID().toString() + extension;

            // 2. Security: Path Traversal Prevention
            Path destinationFile = this.rootLocation.resolve(Paths.get(storedName))
                    .normalize().toAbsolutePath();

            if (!destinationFile.getParent().equals(this.rootLocation.toAbsolutePath())) {
                throw new RuntimeException("Cannot store file outside current directory.");
            }

            // 3. Write bytes (Efficiently handled by Virtual Threads)
            try (var inputStream = file.getInputStream()) {
                Files.copy(inputStream, destinationFile, StandardCopyOption.REPLACE_EXISTING);
            }

            return new StorageResult(storedName, basePublicUrl + storedName);

        } catch (IOException e) {
            throw new RuntimeException("Failed to store file.", e);
        }
    }

    private String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains("."))
            return "";
        return fileName.substring(fileName.lastIndexOf("."));
    }
}
