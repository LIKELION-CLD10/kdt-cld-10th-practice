package solution.p16;

public class Main {
    public static void main(String[] args) {
        int off = 1430, on = 15;
        int previousTransfers = 2;

        // 밤 11시 50분에 내려 다음 날 0시 15분에 탔어요.
        // 15 - 1430 = -1415에 하루치 1440분을 더하면 25분이에요.
        int gap = on - off;
        if (gap < 0) gap += 1440;

        // 30분 이내이고 이전 환승이 2회 미만일 때만 할인돼요.
        // 이번에는 25분이 지났지만 이미 두 번 환승했으니 일반 요금이에요.
        System.out.println(gap <= 30 && previousTransfers < 2 ? "환승" : "일반");
        System.out.println(gap + "분");
    }
}
