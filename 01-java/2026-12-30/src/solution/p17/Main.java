package solution.p17;

public class Main {
    public static void main(String[] args) {
        var input = new java.util.Scanner(System.in);

        // 예시 입력 1410 120 1320 180
        // 밤 11시 30분에 들어와 120분 동안 주차해요. 심야 요금은 밤 10시부터 180분 동안 붙어요.
        int start = input.nextInt(), stay = input.nextInt();
        int night = input.nextInt(), span = input.nextInt();

        // 심야 요금이 시작되는 밤 10시를 0분으로 놓으면 밤 11시 30분은 90분이에요.
        // 자정을 지나 입차해도 계산할 수 있게 하루치 1440분을 더하고 나머지를 구해요.
        // (1410 - 1320 + 1440) % 1440 = 90
        int from = (start - night + 1440) % 1440;

        // 차가 나간 시각은 90 + 120 = 210분이에요. 시계로는 새벽 1시 30분이에요.
        int end = from + stay;

        // 심야 요금은 새벽 1시인 180분에 끝나고 차는 210분에 나가요.
        // Math.min으로 먼저 끝나는 180분을 골라 입차 시각 90분을 빼면 90분이에요.
        // 심야 요금이 끝난 뒤 입차하면 뺀 값이 음수가 돼요. 이때는 Math.max로 0분을 골라요.
        int today = Math.max(0, Math.min(end, span) - from);

        // 다음 날 심야 요금은 밤 10시인 1440분에 시작해서 1440 + 180 = 1620분에 끝나요.
        // 차는 210분에 이미 나갔어요. 210 - 1440 = -1230이므로 Math.max가 0분을 골라요.
        // 밤 11시부터 다음 날 밤 11시까지 주차하면 다음 날 밤에 60분이 더 붙어요.
        int tomorrow = Math.max(0, Math.min(end, 1440 + span) - 1440);

        // 첫 번째 밤 90분과 다음 날 밤 0분을 더해 90분을 출력해요.
        System.out.println((today + tomorrow) + "분");
    }
}
