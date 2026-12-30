package solution.p03;

public class Main {
    public static void main(String[] args) {
        int seconds = 125;

        // 125초에 60초가 몇 번 들어갈까요?
        // 125 / 60으로 몫인 2분을, 125 % 60으로 나머지인 5초를 구해요.
        System.out.println(seconds / 60 + "분 " + seconds % 60 + "초");
    }
}
