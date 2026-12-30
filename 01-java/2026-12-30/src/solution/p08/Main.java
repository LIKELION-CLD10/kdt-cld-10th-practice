package solution.p08;

public class Main {
    public static void main(String[] args) {
        int before = 7, today = 2;

        // 괄호 없이 "도장 " + before + today를 계산하면 "도장 7" 뒤에 2가 붙어요.
        // 괄호 안에서 7 + 2를 먼저 계산하면 "도장 9개"가 나와요.
        System.out.println("도장 " + (before + today) + "개");
    }
}
