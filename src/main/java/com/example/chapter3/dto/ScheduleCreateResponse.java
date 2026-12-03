package com.example.chapter3.dto;


import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ScheduleCreateResponse {

    private final Long id;
    private final String title;
    private final String content;
    private final String author;
    private final Long password;
    private  final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;


    public ScheduleCreateResponse(Long id, String title, String content, String author, Long password, LocalDateTime createdAt, LocalDateTime modifiedAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.author = author;
        this.password = password;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }
}

