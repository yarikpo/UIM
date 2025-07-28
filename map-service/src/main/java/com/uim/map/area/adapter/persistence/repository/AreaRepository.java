package com.uim.map.area.adapter.persistence.repository;

import com.uim.map.area.adapter.persistence.entity.AreaEntity;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

public interface AreaRepository extends MongoRepository<AreaEntity, String> {

  @Query(
      """
            { "_id": ?0, "reportId": null, "userId": ?2 }
            """)
  @Update(
      """
            { "$set": { "reportId": ?1 }}
            """)
  long updateAreaReportId(String areaId, String reportId, String userId);

  @Query(
      """
            { "userId": ?0 }
            """)
  List<AreaEntity> findAllByUserId(String userId);

  @Query(
      """
            { '_id': { '$in': ?0 }, 'userId': ?1 }
            """)
  List<AreaEntity> findByIdIn(List<String> areaIds, String userId);
}
