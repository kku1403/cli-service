package org.example.domain.article.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.example.domain.AppContext;
import org.example.domain.article.entity.Article;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ArticleRepository {
    private final List<Article> articles = new ArrayList<>();
    private final String filePath = AppContext.filePath;
    private final ObjectMapper objectMapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    private int lastId;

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

    //파일로 저장
    public void save() throws IOException {

        //폴더 확인해서 없으면 생성
        File file = new File(filePath);
        File parentDir = file.getParentFile();
        if(parentDir != null && !parentDir.exists()) {
            boolean created = parentDir.mkdirs();
            if(!created) throw new IOException();
        }

        //내림차순 정렬
        List<Article> sortedArticles = new ArrayList<>(articles);
        sortedArticles.sort((Comparator.comparing(Article::getId)).reversed());

        //파일에 저장
        objectMapper.writeValue(file, sortedArticles);
    }

    //초기에 자동 로드
    public void load() throws IOException {
        //파일 확인
        File file = new File(filePath);
        if(!file.exists()) {
            lastId = 0;
            return;
        }

        //데이터 로드
        List<Article> loadedArticles = objectMapper.readValue(file, new TypeReference<List<Article>>() {});
        articles.clear();
        articles.addAll(loadedArticles);

        //마지막 id 가져오기
        if(articles.isEmpty()) lastId = 0;
        else lastId = articles.get(0).getId();
    }

    public List<Article> list() {
        return articles;
    }

    public void write(String title, String content) {
        LocalDateTime now = LocalDateTime.now();
        String regDate = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        articles.add(new Article(++lastId, title, content, regDate));
    }

    public int getLastId() {
        return lastId;
    }
}
