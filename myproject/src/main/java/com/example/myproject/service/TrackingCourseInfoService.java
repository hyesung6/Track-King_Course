package com.example.myproject.service;

import com.example.myproject.dto.TrackingCourseInfoForm;
import com.example.myproject.entity.TrackingCourseInfo;
import com.example.myproject.repository.TrackingCourseInfoRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class TrackingCourseInfoService {

    @Autowired
    private TrackingCourseInfoRepository trackingCourseInfoRepository;

    public List<TrackingCourseInfo> index() {
        return (List<TrackingCourseInfo>)trackingCourseInfoRepository.findAll();
    }

    public TrackingCourseInfo show(Long id) {
        return trackingCourseInfoRepository.findById(id).orElse(null);
    }

    public TrackingCourseInfo create(TrackingCourseInfo entity) {
        return trackingCourseInfoRepository.save(entity);
    }

    public TrackingCourseInfo update(Long id, TrackingCourseInfoForm dto) {
        //1. 수정용 엔티티 생성
        TrackingCourseInfo trackingCourseInfo = dto.toEntity();
        log.info("{}, {}", id, trackingCourseInfo.toString());

        //2. 대상 엔티티를 조회
        TrackingCourseInfo target = trackingCourseInfoRepository.findById(id).orElse(null);

        //3. 잘못된 요청 처리 검사
        if(target == null || id != trackingCourseInfo.getId()){
            log.info("잘못된 요청");
            return null;
        }

        //4. 업데이트 및 정상 응답
        target.patch(trackingCourseInfo);

        TrackingCourseInfo updated = trackingCourseInfoRepository.save(target);
        return updated;
    }

    public TrackingCourseInfo delete(Long id) {
        //대상 찾기
        TrackingCourseInfo target = trackingCourseInfoRepository.findById(id).orElse(null);

        //잘못된 요청 처리
        if (target == null) {
            return null;
        }

        //대상 삭제
        trackingCourseInfoRepository.delete(target);
        return target;
    }

    @Transactional //해당 메소드를 트랜젝션으로 묶는다
    public List<TrackingCourseInfo> createTrackingCourseInfos(List<TrackingCourseInfoForm> dtos) {
        List<TrackingCourseInfo> artcleList = dtos.stream()
                .map(dto -> dto.toEntity())
                .collect(Collectors.toList());

        //entity 묶음을 DB 저장
        artcleList.stream().forEach(trackingCourseInfo -> trackingCourseInfoRepository.save(trackingCourseInfo));

        //강제 예외 발생
        trackingCourseInfoRepository.findById(-1L).orElseThrow(
                ()->new IllegalArgumentException("결제 실패")
        );

        return null;
    }


}
