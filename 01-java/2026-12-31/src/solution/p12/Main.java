package solution.p12;

public class Main {
    public static void main(String[] args) {
        int n = 6;
        // 2차원 배열의 첫 줄은 정문 기록이고 둘째 줄은 후문 기록이에요.
        int[][] labels = {{4, 1}, {5, 2}};
        int missing = findMissing(n, labels);
        System.out.println(missing + "번");
    }

    static int findMissing(int n, int[][] labels) {
        // 처음에는 모든 칸이 false이고, 사용한 보관함만 true로 바꿔요.
        boolean[] found = new boolean[n];
        // 바깥 반복문은 접수처를 한 곳씩 선택해요.
        for (int row = 0; row < labels.length; row++) {
            // 접수처마다 기록 수가 달라서 안쪽 반복문은 현재 줄의 길이만큼만 돌아요.
            for (int col = 0; col < labels[row].length; col++) {
                int id = labels[row][col];
                // 번호는 1부터, 인덱스는 0부터라서 4번은 found[3]에 표시해요.
                found[id - 1] = true;
            }
        }

        // 1번부터 확인하면 처음 찾은 빈 보관함의 번호가 가장 작아요.
        for (int i = 0; i < n; i++) {
            if (!found[i]) {
                // 첫 빈칸의 인덱스가 2이면 보관함 번호는 3번이에요.
                return i + 1;
            }
        }
        // 모든 칸을 확인해도 빈 보관함이 없을 때만 여기까지 와요.
        return -1;
    }
}
