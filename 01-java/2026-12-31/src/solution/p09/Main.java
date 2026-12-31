package solution.p09;

public class Main {
    public static void main(String[] args) {
        int[] temps = {12, 15, 15, 11, 14};
        // 메서드가 돌려준 날 수를 days에 저장해 출력에 사용해요.
        int days = countWarmerDays(temps);
        System.out.println(days + "일");
    }

    static int countWarmerDays(int[] temps) {
        int warmer = 0;
        // 첫날은 비교할 전날이 없어서 두 번째 날인 인덱스 1부터 시작해요.
        for (int i = 1; i < temps.length; i++) {
            // i - 1은 전날의 위치예요. >를 쓰면 기온이 같은 날은 세지 않아요.
            if (temps[i] > temps[i - 1]) {
                warmer++;
            }
        }
        // 반복이 끝나면 세어 둔 날 수를 main으로 돌려줘요.
        return warmer;
    }
}
