package solution.p07;

public class Main {
    public static void main(String[] args) {
        String choice = new java.util.Scanner(System.in).nextLine();

        // "포장"을 입력하면 "포장"에 해당하는 줄만 실행해요.
        // "배달"처럼 두 주문 방식에 모두 해당하지 않으면 default로 넘어가요.
        switch (choice) {
            case "매장" -> System.out.println("머그잔");
            case "포장" -> System.out.println("테이크아웃 컵");
            default -> System.out.println("매장 또는 포장을 선택해 주세요.");
        }
    }
}
