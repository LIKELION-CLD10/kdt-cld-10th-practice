package solution.p01;

public class Main {
    public static void main(String[] args) {
        // String[]는 문자열 여러 개를 순서대로 담는 배열이에요.
        String[] songs = {"밤편지", "산책", "선물"};
        // 곡이 3개면 인덱스는 0, 1, 2라서 i가 songs.length보다 작을 때만 읽어요.
        for (int i = 0; i < songs.length; i++) {
            // songs[i]로 i번 칸의 곡 제목을 꺼내고 println으로 줄을 바꿔요.
            System.out.println(songs[i]);
        }
    }
}
