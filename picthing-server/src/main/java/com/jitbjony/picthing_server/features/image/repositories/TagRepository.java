package com.jitbjony.picthing_server.features.image.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.jitbjony.picthing_server.features.image.domain.entities.TagEntity;

@Repository
public interface TagRepository extends JpaRepository<TagEntity, UUID> {

    Optional<TagEntity> findByName(String name);

    // @Query("SELECT t FROM TagEntity t LEFT JOIN Image i ON t.id = i.tag.id GROUP
    // BY t.id ORDER BY COUNT(i.id) DESC")
    @Query("SELECT DISTINCT t FROM TagEntity t LEFT JOIN FETCH t.images")
    List<TagEntity> findAllByTagsCount();

}
