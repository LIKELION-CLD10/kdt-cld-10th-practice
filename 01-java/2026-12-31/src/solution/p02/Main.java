package solution.p02;

public class Main {
    public static void main(String[] args) {
        // new int[3]으로 만든 정수 배열은 처음에 세 칸이 모두 0이에요.
        int[] degrees = new int[3];
        degrees[0] = 6;
        degrees[1] = 7;
        degrees[2] = 11;

        // 10시는 두 번째 칸이에요. degrees[1]에 8을 넣으면 기존 값 7이 바뀌어요.
        degrees[1] = 8;

        for (int i = 0; i < degrees.length; i++) {
            // 첫 기록이 9시라서 인덱스 i에 9를 더하면 해당 시각이 돼요.
            System.out.println((9 + i) + "시 " + degrees[i] + "도");
        }
    }
}
