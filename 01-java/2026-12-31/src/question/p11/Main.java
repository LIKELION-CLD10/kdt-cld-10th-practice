package question.p11;

public class Main {
    public static void main(String[] args) {
        int played = 4;
        int added = 2;
        // TODO 디버거로 첫 호출 전후의 played를 확인하고 두 호출을 countAfterPlays 한 번으로 바꾸세요.
        nextCount(played);
        nextCount(played);
        System.out.println(played);
    }

    // TODO countAfterPlays를 선언하고 nextCount를 반복해서 호출하세요.

    static int nextCount(int played) {
        return played + 1;
    }
}
