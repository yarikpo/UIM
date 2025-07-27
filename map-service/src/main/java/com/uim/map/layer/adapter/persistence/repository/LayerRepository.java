package com.uim.map.layer.adapter.persistence.repository;

import com.uim.map.layer.adapter.persistence.entity.LayerEntity;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface LayerRepository extends MongoRepository<LayerEntity, String> {

  @Query(value = "{}")
  List<LayerEntity> findAll();

  @Query(
      """
            { '_id': { '$in': ?0 } }
            """)
  List<LayerEntity> findByIdIn(List<String> layerIds);
}
