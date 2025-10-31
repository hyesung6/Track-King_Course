package com.example.myproject.controller;

import com.example.myproject.dto.TrackingCourseInfoForm;
import com.example.myproject.entity.TrackingCourseInfo;
import com.example.myproject.repository.TrackingCourseInfoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
@Controller
public class TrackingCourseInfoController {
    @Autowired
    private TrackingCourseInfoRepository trackingCourseInfoRepository;

    @GetMapping("/tracking/new")
    public String newTrackingCourseInfoForm(Model model){
        List<Integer> ages = IntStream.rangeClosed(10, 80)
                .boxed()
                .collect(Collectors.toList());
        model.addAttribute("ages", ages);
        return "tracking/new";
    }

    @PostMapping("/tracking/create")
    public String createTrackingCourseInfo(TrackingCourseInfoForm form){

        //1. dto를 entity로 변환
        TrackingCourseInfo trackingCourseInfo = form.toEntity();

        //2. repository에게 entity를 DB에 저장하게 함
        TrackingCourseInfo saved = trackingCourseInfoRepository.save(trackingCourseInfo);
        return "redirect:/tracking";
    }

    @GetMapping("/tracking/{id}")
    public String show(@PathVariable Long id, Model model){
        //id로 데이터를 가져옴
        TrackingCourseInfo trackingCourseInfoEntity = trackingCourseInfoRepository.findById(id).orElse(null);

        //가져온 데이터를 모델에 등록
        model.addAttribute("tracking", trackingCourseInfoEntity);

        //보여줄 페이지 설정
        return "tracking/show";
    }

    @GetMapping("/tracking")
    public String index(Model model){
        //모든 데이터를 가져옴
        List<TrackingCourseInfo> trackingCourseInfos = (List<TrackingCourseInfo>)trackingCourseInfoRepository.findAll();

        //가져온 데이터를 모델에 등록
        model.addAttribute("trackingList", trackingCourseInfos);

        //보여줄 페이지 설정
        return "tracking/index";
    }

    @GetMapping("/tracking/{id}/edit")
    public String edit(@PathVariable Long id, Model model){
        //수정할 데이터 가져오기
        TrackingCourseInfo articleEntity = trackingCourseInfoRepository.findById(id).orElse(null);

        //모델에 데이터 등록
        model.addAttribute("tracking", articleEntity);

        //뷰 페이지 설정
        return "tracking/edit";
    }

    @PostMapping("/tracking/update")
    public String update(TrackingCourseInfoForm form){

        //1. DTO를 엔티티로 변환
        TrackingCourseInfo trackingCourseInfoEntity = form.toEntity();

        //2. 엔티티를 DB로 저장
        TrackingCourseInfo target = trackingCourseInfoRepository.findById(trackingCourseInfoEntity.getId()).orElse(null);

        if(target != null){
            trackingCourseInfoRepository.save(trackingCourseInfoEntity);
        }

        //3. 수정 결과 페이지로 리다이렉트
        return "redirect:/tracking/"+trackingCourseInfoEntity.getId();
    }

    @GetMapping("/tracking/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes rttr){

//        1. 삭제 대상을 가져옴
        TrackingCourseInfo target = trackingCourseInfoRepository.findById(id).orElse(null);

//        2. 대상을 삭제
        if(target != null){
            trackingCourseInfoRepository.delete(target);
            rttr.addFlashAttribute("msg", "삭제가 완료되었습니다.");
        }

//        3. 결과 페이지로 리다이렉트
        return "redirect:/tracking";
    }
}
