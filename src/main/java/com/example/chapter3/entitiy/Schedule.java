package com.example.chapter3.entitiy;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "schedules")
public class Schedule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String content;
    private String author;
    private Long password;

    public Schedule(String title,String content,String author,Long password) {
                        this.title = title;
                        this.content = content;
                        this.author = author;
                        this.password = password;
    }
    public void update(String title, String author) {
        this.title =title;
        this.author = author;
    }

}