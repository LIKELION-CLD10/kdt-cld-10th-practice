package solution.p18;

public class Main {
    static long refund(int paid, int units, int before, int count) {
        // 남은 잔 수는 units - before예요. 3잔 중 2잔을 이미 반납했다면 1잔만 남아요.
        // count가 아주 크면 before + count가 int 범위를 넘을 수 있어 남은 잔 수와 먼저 비교해요.
        if (count <= 0 || count > units - before) return -1;

        // 1,000원에 산 3잔 중 한 잔을 먼저 반납했다면 지금까지 받은 금액은 1000 × 1 / 3 = 333원이에요.
        // 곱셈 결과가 int 범위를 넘을 수 있으므로 곱하기 전에 paid를 long으로 바꿔요.
        long past = (long) paid * before / units;

        // 이번에 2잔을 더 반납하면 총 3잔이에요. 지금까지 받아야 할 금액은 1000 × 3 / 3 = 1000원이에요.
        long next = (long) paid * (before + count) / units;

        // 이번에 돌려줄 금액은 전체 1000원에서 이미 받은 333원을 뺀 667원이에요.
        return next - past;
    }
    static void print(long value) {
        // 잘못된 요청은 -1을 돌려줘요. 정상 요청으로 0원을 돌려주는 경우에는 0원을 출력해요.
        System.out.println(value < 0 ? "거절" : value + "원");
    }
    public static void main(String[] args) {
        // 각 줄은 결제액, 구매한 잔 수, 이미 반납한 잔 수, 이번에 반납할 잔 수 순서예요.
        // 첫 두 줄은 333원과 667원, 마지막 줄은 남은 1잔보다 많이 요청해서 거절이에요.
        print(refund(1000, 3, 0, 1));
        print(refund(1000, 3, 1, 2));
        print(refund(1000, 3, 2, 2));
    }
}
