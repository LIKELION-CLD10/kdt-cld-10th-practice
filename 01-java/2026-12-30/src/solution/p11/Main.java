package solution.p11;

public class Main {
    public static void main(String[] args) {
        boolean weekday = true, hasCoupon = true;
        int hour = 9;
        int price;

        // 평일이면서 10시보다 이른 경우에만 조조 요금이에요.
        // 평일 9시는 첫 조건이 맞으므로 쿠폰이 있어도 8000원으로 끝나요.
        if (weekday && hour < 10) price = 8000;
        // 21시부터는 요일과 관계없이 심야 요금이에요.
        else if (hour >= 21) price = 9000;
        // 나머지 시간에는 쿠폰이 있으면 10000원, 없으면 12000원을 골라요.
        else price = hasCoupon ? 10000 : 12000;
        System.out.println(price + "원");
    }
}
