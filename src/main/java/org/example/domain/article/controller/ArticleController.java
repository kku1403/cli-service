package org.example.domain.article.controller;

import org.example.domain.AppContext;
import org.example.domain.article.entity.Article;
import org.example.domain.article.service.ArticleService;

import java.util.Scanner;

public class ArticleController {
    Scanner sc = AppContext.scanner;
    ArticleService articleService = AppContext.articleService;

    public void updateArticle(String id) {
        int targetId;


        try {
            targetId = Integer.parseInt(id);
        } catch (Exception e) {
            System.out.println("다시 입력해주세요. (형식: update [id])");
            return;
        }


        Article targetArticle = articleService.findById(targetId);
        if(targetArticle == null) {
            System.out.printf("%d번 게시글이 존재하지 않습니다.\n", targetId);
            return;
        }


        System.out.printf("제목 (현재: %s): ", targetArticle.getTitle());
        String newTitle = sc.nextLine();
        System.out.printf("내용 (현재: %s): ", targetArticle.getContent());
        String newContent = sc.nextLine();


        articleService.update(targetArticle, newTitle, newContent);


        System.out.println("=> 게시글이 수정되었습니다.\n");
    }

    public void listArticles() {
        StringBuffer sb = new StringBuffer();

        for(Article article : articleService.list()) {
            String listFormat = String.format("%d|%s|%s\n", article.getId(), article.getTitle(), article.getContent());
            sb.append(listFormat);
        }
        System.out.println(sb);
    }

}