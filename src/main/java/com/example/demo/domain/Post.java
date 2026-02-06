package com.example.demo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data // 자동으로 getter, setter 만들어줌
@Entity // DB 테이블로 쓸 거란걸 명시
public class Post {
    @Id // 기본키 설정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 기본키에 붙여쓰는 어노. 값을 자동으로 채워줌(보통 1, 2, 3... )
    private Long id;

    private String title;
    private String content;
    private String writer;
}
