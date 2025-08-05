package org.example.domain.article.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Article {
    private int id;
    private String title;
    private String content;
    private String regDate;

    public Article(int id, String title, String content, String regDate) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.regDate = regDate;
    }
}