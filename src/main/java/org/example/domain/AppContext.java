package org.example.domain;

import org.example.domain.article.controller.ArticleController;
import org.example.domain.article.repository.ArticleRepository;
import org.example.domain.article.service.ArticleService;
import org.example.domain.system.controller.SystemController;

import java.util.Scanner;

public class AppContext {
    public static Scanner scanner;
    public static String filePath;

    public static ArticleRepository articleRepository;
    public static ArticleService articleService;
    public static ArticleController articleController;
    public static SystemController systemController;

    public static void renew(Scanner sc, String fp) {
        scanner = sc;
        filePath = fp;

        articleRepository = new ArticleRepository();
        articleService = new ArticleService();
        articleController = new ArticleController();
        articleService = new ArticleService();
    }

    public static void renew() {
        renew(new Scanner(System.in), "db/articles.json");
    }
}
