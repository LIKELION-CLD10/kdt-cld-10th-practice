package solution.p15;

public class Main {
    public static void main(String[] args) {
        int width = 15, height = 10;
        int paperW = 10, paperH = 15;

        // 가로와 세로가 모두 들어가야 해요. 지금은 사진 가로 15가 용지 가로 10보다 커요.
        if (width <= paperW && height <= paperH) System.out.println("그대로");
        // 사진을 90도 돌리면 가로 10, 세로 15가 되어 용지에 딱 맞아요.
        else if (height <= paperW && width <= paperH) System.out.println("회전");
        else System.out.println("다른 용지");
    }
}
