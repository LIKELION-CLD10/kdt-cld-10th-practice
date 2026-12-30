package solution.p10;

public class Main {
    public static void main(String[] args) {
        int eggs = 14;

        // 14개를 6개씩 담으면 두 상자가 꽉 차고 2개가 남아요.
        // 남은 달걀이 하나라도 있으면 상자가 하나 더 필요해요.
        // 한 상자에 담는 6개보다 1 작은 5를 더하면 남은 달걀이 있을 때만 몫이 1 커져요.
        // 14개는 19 / 6 = 3상자, 12개는 17 / 6 = 2상자예요.
        int boxes = (eggs + 5) / 6;

        // 세 상자에 18개까지 담을 수 있으니 빈칸은 18 - 14 = 4개예요.
        int empty = boxes * 6 - eggs;
        System.out.println(boxes + "상자 / 빈칸 " + empty + "개");
    }
}
