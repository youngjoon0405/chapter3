package com.example.chapter3.dto;


import lombok.Getter;

@Getter
public class ScheduleUpdateRequest {
        private String title;
        private String author;
        private Long password;
}
