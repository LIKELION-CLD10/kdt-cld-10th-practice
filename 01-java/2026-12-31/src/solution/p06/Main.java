package solution.p06;

public class Main {
    public static void main(String[] args) {
        int[] prices = {1800, 2500, 0, 900};
        // 여러 상품의 가격을 더한 합계는 int 범위를 넘을 수 있어 long에 담아요.
        long total = 0;
        int i = 0;
        // 결제 버튼을 누른 기록이 없어도 배열 끝에서 멈추도록 먼저 길이를 확인해요.
        while (i < prices.length) {
            int price = prices[i];
            if (price == 0) {
                // 0은 결제 버튼을 눌렀다는 뜻이라 다음 손님의 가격을 읽기 전에 멈춰요.
                break;
            }
            total += price;
            // i를 1 늘려 다음 상품으로 넘어가요. 이 줄이 없으면 같은 가격을 계속 더해요.
            i++;
        }
        System.out.println(total + "원");
    }
}
