package org.example.standard.util;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

public class TestUtil {
    //콘솔 출력
    private static final PrintStream ORIGINAL_OUT = System.out;

    //메모리 출력(저장)
    private static PrintStream CURRENT_OUT;

    public static Scanner genScanner(String input) {
        return new Scanner(input);
    }

    public static ByteArrayOutputStream setOutToByteArray() {
        //출력 저장할 메모리 생성
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        //메모리에 출력되는 PrintStream 설정
        CURRENT_OUT = new PrintStream(byteArrayOutputStream, true);

        //메모리에 출력되도록 설정
        System.setOut(CURRENT_OUT);

        return byteArrayOutputStream;
    }

    public static void clearSetOutToByteArray() {
        //콘솔 출력으로 복원
        System.setOut(ORIGINAL_OUT);
        CURRENT_OUT.close();
        CURRENT_OUT = null;
    }
}
