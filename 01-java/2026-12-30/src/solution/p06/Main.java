package solution.p06;

public class Main {
    public static void main(String[] args) {
        int points = new java.util.Scanner(System.in).nextInt();

        // 딱 10포인트일 때도 무료 음료를 받을 수 있어서 >=를 써요.
        // 9포인트라면 아래 else에서 10 - 9로 부족한 1포인트를 구해요.
        if (points >= 10) System.out.println("무료 음료를 고르세요.");
        else System.out.println((10 - points) + "포인트 더 모아 주세요.");
    }
}
