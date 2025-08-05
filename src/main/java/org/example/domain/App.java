package org.example.domain;

import java.util.*;

public class App {
    Scanner sc;

    public App() {
        this.sc = new Scanner(System.in);
    }

    public App(Scanner sc) {
        this.sc = sc;
    }

    public void run() {

        //예시 게시글 생성
        Article newArticle = new Article(3, "자바 공부", "자바 텍스트 게시판 만들기", "2025-08-03");

        //리스트
        List<Article> articles = new ArrayList<>();
        articles.add(newArticle);

//        //맵
//        Map<Integer, Article> articles = new HashMap<>();
//        articles.put(newArticle.getId(), newArticle);

        while(true) {
            System.out.print("명령어 : ");
            String[] input = sc.nextLine().split(" ");
            String command = input[0];

            switch(command) {
                case "update" -> {

                    int targetId;

                    try {
                        targetId = Integer.parseInt(input[1]);
                    } catch (Exception e) {
                        System.out.println("다시 입력해주세요. (형식: update [id])");
                        continue;
                    }

                    //리스트
                    Article targetArticle = articles.stream()
                            .filter(a -> a.getId() == targetId)
                            .findFirst()
                            .orElse(null);


//                    //맵
//                    Article targetArticle = articles.getOrDefault(targetId, null);

                    if(targetArticle == null) {
                        System.out.printf("%d번 게시글이 존재하지 않습니다.", targetId);
                        continue;
                    }

                    System.out.printf("제목 (현재: %s): ", targetArticle.getTitle());
                    String newTitle = sc.nextLine();

                    System.out.printf("내용 (현재: %s): ", targetArticle.getContent());
                    String newContent = sc.nextLine();

                    targetArticle.setTitle(newTitle);
                    targetArticle.setContent(newContent);

                    System.out.println("=> 게시글이 수정되었습니다.\n");
                }
                case "list" -> {
                    StringBuffer sb = new StringBuffer();

                    //리스트
                    for(Article article : articles) {
                        String listFormat = String.format("%d|%s|%s\n", article.getId(), article.getTitle(), article.getContent());
                        sb.append(listFormat);
                    }
                    System.out.println(sb);

//                    //맵
//                    for(Article article : articles.values()) {
//                        String listFormat = String.format("%d|%s|%s\n", article.getId(), article.getTitle(), article.getContent());
//                        sb.append(listFormat);
//                    }
                }
                default -> {
                    System.out.println("프로그램을 종료합니다.");
                    return;
                }
            }
        }
    }
}

class Article {
    private int id;
    private String title;
    private String content;
    private String regDate;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getRegDate() {
        return regDate;
    }

    public void setRegDate(String regDate) {
        this.regDate = regDate;
    }

    public Article(int id, String title, String content, String regDate) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.regDate = regDate;
    }
}
