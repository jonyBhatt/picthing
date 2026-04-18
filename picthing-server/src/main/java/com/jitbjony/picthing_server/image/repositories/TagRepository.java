package com.jitbjony.picthing_server.image.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jitbjony.picthing_server.image.domain.entities.TagEntity;

@Repository
public interface TagRepository extends JpaRepository<TagEntity, UUID> {

}
