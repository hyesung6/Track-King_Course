package com.example.myproject.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalTime;

@Entity
@AllArgsConstructor
@ToString
@NoArgsConstructor
@Getter
@Setter
public class TrackingCourseInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String courseName;

    @Column
    private String sex;

    @Column
    private Long age;

    @Column
    private String difficulty;

    @Column
    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime requiredTime;

public void patch(TrackingCourseInfo trackingCourseInfo) {
    if(trackingCourseInfo.sex != null)
        this.sex = trackingCourseInfo.sex;
    if(trackingCourseInfo.age != null)
        this.age = trackingCourseInfo.age;
    if(trackingCourseInfo.difficulty != null)
        this.difficulty = trackingCourseInfo.difficulty;
    if(trackingCourseInfo.requiredTime != null)
        this.requiredTime = trackingCourseInfo.requiredTime;
};}


