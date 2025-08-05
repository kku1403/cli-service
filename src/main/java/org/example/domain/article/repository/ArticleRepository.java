package org.example.domain.article.repository;

import org.example.domain.article.entity.Article;

import java.util.ArrayList;
import java.util.List;

public class ArticleRepository {
    private final List<Article> articles = new ArrayList<>();

    public ArticleRepository() {
        //임의 게시글 생성
        Article newArticle = new Article(3, "자바 공부", "자바 텍스트 게시판 만들기", "2025-08-03");
        articles.add(newArticle);
    }

    public Article findById(int id) {
        return articles.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void update(Article article, String title, String content) {
        article.setTitle(title);
        article.setContent(content);
    }

    public List<Article> list() {
        return articles;
    }
}
