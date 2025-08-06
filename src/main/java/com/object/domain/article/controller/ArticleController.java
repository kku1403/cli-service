package com.object.domain.article.controller;

import com.object.AppContext;
import com.object.Rq;
import com.object.domain.article.entity.Article;
import com.object.domain.article.service.ArticleService;

import java.io.IOException;
import java.util.Scanner;

public class ArticleController {
    private final Scanner sc = AppContext.scanner;
    private final ArticleService articleService = AppContext.articleService;

    public void updateArticle(Rq rq) {
        int targetId = rq.getIdParam();;


        if (targetId == -1) {
            printMessage("다시 입력해주세요. (형식: update [id])");
            return;
        }


        Article targetArticle = articleService.findById(targetId);
        if(targetArticle == null) {
            printMessage(String.format("%d번 게시글이 존재하지 않습니다.", targetId));
            return;
        }


        System.out.printf("제목 (현재: %s): ", targetArticle.getTitle());
        String newTitle = sc.nextLine().trim();
        System.out.printf("내용 (현재: %s): ", targetArticle.getContent());
        String newContent = sc.nextLine().trim();


        articleService.update(targetArticle, newTitle, newContent);


        printMessage("게시글이 수정되었습니다.");
    }

    public void saveArticles() {
        try {
            articleService.save();
            printMessage("저장되었습니다.");
        } catch (IOException e) {
            handleIOException("저장");
        }
    }

    public void loadArticlesAndLastId() {
        try {
            articleService.load();
            printMessage("데이터가 로드되었습니다.");
        } catch (IOException e) {
            handleIOException("데이터 로드");
        }
    }

    public void writeArticle(){
        System.out.print("제목: ");
        String title = sc.nextLine().trim();
        System.out.print("내용: ");
        String content = sc.nextLine().trim();

        articleService.write(title, content);
        printMessage("게시글이 등록되었습니다.");
    }

    public void listArticles() {
        StringBuffer sb = new StringBuffer();

        for(Article article : articleService.list()) {
            String listFormat = String.format("%d|%s|%s\n", article.getId(), article.getTitle(), article.getContent());
            sb.append(listFormat);
        }
        System.out.println(sb);
    }

    private void printMessage(String message) {
        System.out.println("=> " + message + "\n");
    }

    private void handleIOException(String action) {
        System.out.printf("=> %s에 실패했습니다.\n\n", action);
    }
}
