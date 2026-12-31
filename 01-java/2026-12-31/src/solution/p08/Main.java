package solution.p08;

public class Main {
    public static void main(String[] args) {
        int[] books = {2, 3, 4, 1};
        int limit = 5;
        int total = 0;
        int count = 0;
        // 향상된 for문은 books에 담긴 무게를 순서대로 하나씩 book에 넣어 줘요.
        for (int book : books) {
            // 남은 무게와 비교하면 total + book이 int 범위를 넘는 문제를 피할 수 있어요.
            if (book > limit - total) {
                // 한도를 넘는 책을 만나면 뒤에 더 가벼운 책이 있어도 여기서 멈춰요.
                break;
            }
            // >를 썼으므로 책 무게가 남은 한도와 같을 때도 이 책을 담아요.
            total += book;
            count++;
        }
        System.out.println(count + "권 " + total + "kg");
    }
}
