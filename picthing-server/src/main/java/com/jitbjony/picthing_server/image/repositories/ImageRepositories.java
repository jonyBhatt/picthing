package com.jitbjony.picthing_server.image.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jitbjony.picthing_server.image.domain.entities.Image;

@Repository
public interface ImageRepositories extends JpaRepository<Image, UUID> {

}
