package com.crio.starter.repository;

import java.util.List;

import com.crio.starter.data.MemeEntity;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemeRepository extends MongoRepository<MemeEntity,String> {
    boolean existsByNameAndUrlAndCaption(
        String name, String url, String caption
    );

    // Fetch the latest 100 memes.
    List<MemeEntity> findTop100ByOrderByIdDesc();
}
