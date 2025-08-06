package com.object;

import com.object.domain.article.controller.ArticleController;
import java.util.*;

public class App {
    Scanner sc = AppContext.scanner;;
    ArticleController articleController = AppContext.articleController;

    public void run() {

        //초기 데이터 로드
        articleController.loadArticlesAndLastId();

        while(true) {
            //입력값 처리
            System.out.print("명령어 : ");
            String input = sc.nextLine();
            Rq rq = new Rq(input);
            String command = rq.getCommand();

            //명령어 분기
            switch(command) {
                case "write" -> articleController.writeArticle();
                case "update" -> articleController.updateArticle(rq);
                case "save" -> articleController.saveArticles();
                case "list" -> articleController.listArticles();
                case "exit" -> {
                    System.out.println("=> 프로그램을 종료합니다.\n");
                    return;
                }
                default -> System.out.println("=> 다시 입력해주세요.\n");
            }
        }
    }
}


