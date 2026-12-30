package solution.p18;

public class Checks {
    static void same(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("기대 " + expected + " / 실제 " + actual);
        }
    }
    public static void main(String[] args) {
        // same은 기대한 값과 실제로 돌려받은 값을 비교해요.
        // refund가 long을 반환하므로 기대값에도 L을 붙여요.
        same(333L, Main.refund(1000, 3, 0, 1));
        same(667L, Main.refund(1000, 3, 1, 2));

        // 0원짜리 정상 요청과 남은 잔 수를 넘긴 요청을 구별하는지 확인해요.
        same(0L, Main.refund(0, 3, 0, 1));
        same(-1L, Main.refund(1000, 3, 2, Integer.MAX_VALUE));

        // 20억 원을 10만 잔으로 나눴을 때 마지막 한 잔의 환불액은 20000원이에요.
        same(20000L, Main.refund(2000000000, 100000, 99999, 1));

        // 4잔을 한 번에 돌려줄 때와 2잔, 1잔, 1잔으로 나눠 돌려줄 때를 비교해요.
        // 나눠 받은 899원, 450원, 450원을 더하면 한 번에 받은 1799원과 같아요.
        long whole = Main.refund(1799, 4, 0, 4);
        long split = Main.refund(1799, 4, 0, 2)
            + Main.refund(1799, 4, 2, 1)
            + Main.refund(1799, 4, 3, 1);
        same(whole, split);
        System.out.println("검사 통과");
    }
}
