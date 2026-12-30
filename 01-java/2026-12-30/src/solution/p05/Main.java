package solution.p05;

public class Main {
    public static void main(String[] args) {
        int monday = 2, tuesday = 3;

        // 이틀 동안 마신 커피는 총 5잔이에요.
        // 5 / 2는 정수끼리 나누므로 소수점 아래를 버려서 2가 나와요.
        System.out.println((monday + tuesday) / 2);

        // 2.0을 쓰면 실수로 계산해서 5 / 2.0의 결과는 2.5예요.
        System.out.println((monday + tuesday) / 2.0);
    }
}
