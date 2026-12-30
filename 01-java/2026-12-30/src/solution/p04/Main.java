package solution.p04;

public class Main {
    public static void main(String[] args) {
        java.util.Scanner in = new java.util.Scanner(System.in);

        // 첫 줄에 007을 입력하면 문자열로 읽어서 앞의 0도 남아요.
        String number = in.nextLine();
        // 둘째 줄의 "딸기 라테"도 공백까지 포함해 한 줄로 읽어요.
        String menu = in.nextLine();
        System.out.println(number + "번 손님, " + menu + " 나왔습니다.");
    }
}
