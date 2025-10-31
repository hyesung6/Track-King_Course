package com.example.myproject.repository;

import com.example.myproject.entity.TrackingCourseInfo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrackingCourseInfoRepository extends CrudRepository<TrackingCourseInfo, Long> {
}