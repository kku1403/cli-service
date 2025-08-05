package org.example.domain.article.service;

import org.example.domain.AppContext;
import org.example.domain.article.entity.Article;
import org.example.domain.article.repository.ArticleRepository;

import java.util.List;

public class ArticleService {

    ArticleRepository articleRepository = AppContext.articleRepository;

    public Article findById(int id) {
        return articleRepository.findById(id);
    }

    public void update(Article article, String title, String content) {
        articleRepository.update(article, title, content);
    }

    public List<Article> list() {
        return articleRepository.list();
    }

}
