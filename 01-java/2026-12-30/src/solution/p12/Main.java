package solution.p12;

public class Main {
    public static void main(String[] args) {
        int clipA = 1_500_000_000, clipB = 1_500_000_000;

        // 두 int를 먼저 더하면 합계 30억이 int의 최댓값을 넘어요.
        // 이때 나온 -1294967296이 long에 저장돼요.
        long late = clipA + clipB;

        // 더하기 전에 clipA를 long으로 바꾸면 덧셈도 long으로 계산해요.
        // 이번에는 실제 합계인 3000000000이 나와요.
        long total = (long) clipA + clipB;
        System.out.println(late);
        System.out.println(total);
    }
}
