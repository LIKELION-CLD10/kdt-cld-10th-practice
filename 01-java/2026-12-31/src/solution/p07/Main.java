package solution.p07;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        // menu는 반복 조건과 출력문에서도 쓰므로 반복문 밖에 선언해요.
        int menu;

        // do-while은 조건을 확인하기 전에 입력을 한 번 먼저 받아요.
        do {
            // nextInt는 Run 창에서 입력한 정수 하나를 읽어요.
            menu = scanner.nextInt();
            // 잘못된 번호도 입력 횟수에 포함하므로 번호를 읽을 때마다 1씩 더해요.
            attempts++;
        } while (menu < 1 || menu > 3); // ||는 어느 한쪽이라도 참이면 다시 입력받도록 해요.

        System.out.println(attempts + "회 입력 / 메뉴 " + menu + "번");
    }
}
