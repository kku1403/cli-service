package org.example.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class AppTest {

    @Test
    @DisplayName("수정")
    void update_test() {
        String rs = AppTestRunner.run("""
                update 3
                Java 게시판
                콘솔 기반으로 구현
                """);

        assertThat(rs)
                .contains("명령어 : ")
                .contains("제목 (현재: 자바 공부): ")
                .contains("내용 (현재: 자바 텍스트 게시판 만들기): ")
                .contains("=> 게시글이 수정되었습니다.");
    }

    @Test
    @DisplayName("수정 - 명령어 오류")
    void update_exception_test1() {
        String rs = AppTestRunner.run("""
                update ~~~
                """);
        assertThat(rs)
                .contains("명령어 : ")
                .contains("다시 입력해주세요. (형식: update [id]");
    }

    @Test
    @DisplayName("수정 - 존재하지 않는 id")
    void update_exception_test2() {
        String rs = AppTestRunner.run("""
                update 1
                """);
        assertThat(rs)
                .contains("명령어 : ")
                .contains("1번 게시글이 존재하지 않습니다.");
    }


}
