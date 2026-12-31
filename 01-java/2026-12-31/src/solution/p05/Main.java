package solution.p05;

public class Main {
    public static void main(String[] args) {
        int[] steps = {3200, -1, 0, 4100};
        int days = 0;
        // 합계가 int 범위를 넘을 수 있어서 걸음 수는 long으로 더해요.
        long sum = 0;

        for (int i = 0; i < steps.length; i++) {
            int step = steps[i];
            if (step == -1) {
                // continue는 기록이 빠진 날의 집계만 건너뛰고 다음 날로 넘어가요.
                continue;
            }
            // 0걸음도 기록이 있는 날이므로 days를 1 늘리고 합계에 0을 더해요.
            days++;
            sum += step;
        }
        System.out.println(days + "일 / " + sum + "걸음");
    }
}
