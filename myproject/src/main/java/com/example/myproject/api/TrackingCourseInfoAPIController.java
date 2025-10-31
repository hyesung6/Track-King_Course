package com.example.myproject.api;

import com.example.myproject.dto.TrackingCourseInfoForm;
import com.example.myproject.entity.TrackingCourseInfo;
import com.example.myproject.service.TrackingCourseInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class TrackingCourseInfoAPIController {
    @Autowired
    private TrackingCourseInfoService trackingCourseInfoService;

    //GET 데이터 목록
    @GetMapping("api/trackingCourseInfos")
    public List<TrackingCourseInfo> index(){
        return trackingCourseInfoService.index();
    }

    //GET 단일 데이터
    @GetMapping("api/trackingCourseInfos/{id}")
    public TrackingCourseInfo show(@PathVariable Long id){
        return trackingCourseInfoService.show(id);
    }

    //POST 데이터 추가
    @PostMapping("api/trackingCourseInfos")
    public ResponseEntity<TrackingCourseInfo> create(@RequestBody TrackingCourseInfoForm dto){
        TrackingCourseInfo created = trackingCourseInfoService.create(dto.toEntity());
        return (created != null) ?
                ResponseEntity.status(HttpStatus.OK).body(created):
                ResponseEntity.status(HttpStatus.BAD_REQUEST).build();

    }

    //PATCH 데이터 수정
    @PatchMapping("/api/trackingCourseInfos/{id}")
    public  ResponseEntity<TrackingCourseInfo> update(@PathVariable Long id, @RequestBody TrackingCourseInfoForm dto){

        TrackingCourseInfo updated = trackingCourseInfoService.update(id, dto);
        return (updated != null) ?
                ResponseEntity.status(HttpStatus.OK).body(updated):
                ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    //DELETE
    @DeleteMapping("api/trackingCourseInfos/{id}")
    public ResponseEntity<TrackingCourseInfo>delete(@PathVariable Long id){

        TrackingCourseInfo deleted = trackingCourseInfoService.delete(id);
        return (deleted != null) ?
                ResponseEntity.status(HttpStatus.OK).body(deleted):
                ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @PostMapping("/api/transaction-test")
    public ResponseEntity<TrackingCourseInfo> trantest(@RequestBody List<TrackingCourseInfoForm> dtos){
        List<TrackingCourseInfo> createdList = trackingCourseInfoService.createTrackingCourseInfos(dtos);
        return (createdList != null)?
                ResponseEntity.status(HttpStatus.OK).body((TrackingCourseInfo)createdList):
                ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
}