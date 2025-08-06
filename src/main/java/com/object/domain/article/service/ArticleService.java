package com.object.domain.article.service;

import com.object.AppContext;
import com.object.domain.article.entity.Article;
import com.object.domain.article.repository.ArticleRepository;

import java.io.IOException;
import java.util.List;

public class ArticleService {

    private final ArticleRepository articleRepository = AppContext.articleRepository;

    public Article findById(int id) {
        return articleRepository.findById(id);
    }

    public void update(Article article, String title, String content) {
        articleRepository.update(article, title, content);
    }

    public void save() throws IOException {
        articleRepository.save();
    }

    public void load() throws IOException {
        articleRepository.load();
    }

    public List<Article> list() {
        return articleRepository.list();
    }

    public void write(String title, String content) {
        articleRepository.write(title, content);
    }

}
