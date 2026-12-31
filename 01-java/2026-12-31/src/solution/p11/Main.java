package solution.p11;

public class Main {
    public static void main(String[] args) {
        int played = 4;
        int added = 2;
        // 메서드에서 계산한 최종 횟수를 main의 played에 다시 저장해야 값이 바뀌어요.
        played = countAfterPlays(played, added);
        System.out.println(played);
    }

    static int countAfterPlays(int played, int added) {
        // added가 2이면 i가 0과 1일 때 두 번 반복해요.
        for (int i = 0; i < added; i++) {
            // 반환값을 저장해야 다음 호출에 4 대신 5를 전달할 수 있어요.
            played = nextCount(played);
        }
        // 이 메서드의 played는 main의 변수와 별개라서 최종 횟수를 반환해요.
        return played;
    }

    static int nextCount(int played) {
        // nextCount는 전달받은 값에 1을 더한 결과를 돌려줘요.
        return played + 1;
    }
}
