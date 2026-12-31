package solution.p04;

public class Main {
    public static void main(String[] args) {
        // 사물함마다 사용 중이면 true, 비어 있으면 false를 저장해요.
        boolean[] used = {true, false, false};
        // 사물함 번호는 1부터라서 -1은 아직 빈 사물함을 못 찾았다는 뜻으로 써요.
        int free = -1;

        for (int i = 0; i < used.length; i++) {
            // !는 참과 거짓을 뒤집어서 used[i]가 false일 때 조건이 참이 돼요.
            if (!used[i]) {
                // 배열은 0번 칸부터 시작해서 사물함 번호를 구할 때는 1을 더해요.
                free = i + 1;
                // 첫 번째 빈 사물함을 찾았으니 뒤에 더 있어도 반복을 끝내요.
                break;
            }
        }
        if (free == -1) {
            System.out.println("만석");
        } else {
            System.out.println(free + "번");
        }
    }
}
