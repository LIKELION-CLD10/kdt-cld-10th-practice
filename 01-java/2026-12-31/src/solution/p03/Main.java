package solution.p03;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] weights = {4, 1, 4, 2};
        // 도착 순서를 보관하려고 원본의 길이만큼 복사해 새 배열을 만들어요.
        int[] sorted = Arrays.copyOf(weights, weights.length);
        // Arrays.sort는 전달한 배열을 직접 정렬하므로 복사본인 sorted를 넘겨요.
        Arrays.sort(sorted);

        // Arrays.toString은 배열의 내용을 [4, 1, 4, 2]처럼 읽기 쉬운 문자열로 바꿔요.
        System.out.println(Arrays.toString(weights));
        System.out.println(Arrays.toString(sorted));
    }
}
