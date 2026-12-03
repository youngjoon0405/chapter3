package com.example.chapter3.dto;


import lombok.Getter;

@Getter
public class ScheduleCreateRequest {
    private String title;
    private String content;
    private String author;
    private Long password;

}
