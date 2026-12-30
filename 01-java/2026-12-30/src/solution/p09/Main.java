package solution.p09;

public class Main {
    public static void main(String[] args) {
        // var를 쓰면 자바가 오른쪽 식을 보고 input의 자료형을 Scanner로 정해요.
        var input = new java.util.Scanner(System.in);
        // 500 true를 입력하면 가격 500과 텀블러 사용 여부 true를 차례로 읽어요.
        int price = input.nextInt();
        boolean tumbler = input.nextBoolean();

        // 처음에는 정가를 담고, 텀블러를 썼다면 300원을 빼요. 500 - 300 = 200
        int due = price;
        if (tumbler) due -= 300;

        // 200 true라면 할인 후 -100원이 돼요. 이때도 두 번째 조건을 검사해야 해요.
        // 그래서 else if 대신 if를 한 번 더 써서 결제액을 0원으로 맞춰요.
        if (due < 0) due = 0;
        System.out.println(due + "원");
    }
}
