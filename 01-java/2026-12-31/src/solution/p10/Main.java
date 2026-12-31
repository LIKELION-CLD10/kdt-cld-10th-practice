package solution.p10;

public class Main {
    public static void main(String[] args) {
        int[] chances = {20, 60, 80, 40};
        // 빈 배열의 길이는 0이라 반복문이 한 번도 실행되지 않아요.
        int[] empty = {};
        System.out.println(countRainDays(chances));
        System.out.println(countRainDays(chances, 80));
        System.out.println(countRainDays(empty));
    }

    // 이름은 같고 매개변수의 개수나 자료형이 다른 메서드를 만드는 것을 오버로딩이라고 해요.
    static int countRainDays(int[] chances) {
        // 기준을 따로 받지 않으면 기본값 60을 넘겨 두 번째 메서드에서 계산해요.
        return countRainDays(chances, 60);
    }

    static int countRainDays(int[] chances, int limit) {
        // 메서드를 호출할 때마다 새로 세기 위해 days를 0으로 시작해요.
        int days = 0;
        for (int i = 0; i < chances.length; i++) {
            int chance = chances[i];
            // >=는 기준과 같은 값도 포함하므로 기준이 60이면 60%인 날도 세어요.
            if (chance >= limit) {
                days++;
            }
        }
        return days;
    }
}
