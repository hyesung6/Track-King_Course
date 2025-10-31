package com.example.myproject.dto;

import com.example.myproject.entity.TrackingCourseInfo;
import lombok.AllArgsConstructor;
import lombok.ToString;

import java.time.LocalTime;

@AllArgsConstructor
@ToString
public class TrackingCourseInfoForm {

    private Long id;
    private String courseName;
    private String sex;
    private Long age;
    private String difficulty;
    private LocalTime requiredTime;

    public TrackingCourseInfo toEntity() {
        return new TrackingCourseInfo(id, courseName, sex, age, difficulty, requiredTime);
    }
}
