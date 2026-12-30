package solution.p14;

public class Main {
    public static void main(String[] args) {
        int hour = 23, minute = 40, cycle = 45;

        // 23시 40분을 분으로 바꾸고 세탁 시간 45분을 더해요. 23 × 60 + 40 + 45 = 1465분
        int end = hour * 60 + minute + cycle;

        // 하루는 1440분이에요. 자정 정각도 내일이므로 >=를 써요.
        // 날짜부터 정한 뒤 1465 % 1440으로 자정 이후에 지난 25분을 구해요.
        String day = end >= 1440 ? "내일" : "오늘";
        int clock = end % 1440;

        // 25 / 60은 0시, 25 % 60은 25분이에요.
        // %s는 날짜 글자, %n은 줄바꿈이에요. %02d는 0을 앞에 채워 최소 두 자리로 보여줘요.
        // 그래서 0시 25분은 "내일 00:25"로 출력돼요.
        System.out.printf("%s %02d:%02d%n", day, clock / 60, clock % 60);
    }
}
