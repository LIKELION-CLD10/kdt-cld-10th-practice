package solution.p13;

public class Main {
    public static void main(String[] args) {
        System.out.println(bestTriple("4443888"));
        System.out.println(bestTriple("000"));
        System.out.println(bestTriple("120"));
        System.out.println(bestTriple(""));
        System.out.println(bestTriple("11"));
        System.out.println(bestTriple("8883444"));
    }

    static int bestTriple(String s) {
        // 000도 정답이 될 수 있어서 아직 숫자를 못 찾았다는 뜻으로 -1을 넣어요.
        int biggest = -1;
        // i + 2까지 읽을 수 있어야 해요. 7글자라면 i는 4까지만 움직여요.
        for (int i = 0; i < s.length() - 2; i++) {
            // charAt은 글자 하나를 꺼내고, &&는 두 비교가 모두 참일 때만 참이에요.
            if (s.charAt(i) == s.charAt(i + 1) && s.charAt(i + 1) == s.charAt(i + 2)) {
                // substring은 i부터 i + 3 바로 앞까지 세 글자를 꺼내요.
                // Integer.parseInt는 "000" 같은 문자열을 정수 0으로 바꿔요.
                // Math.max는 지금까지 찾은 값과 새로 찾은 값 중 큰 값을 남겨요.
                biggest = Math.max(biggest, Integer.parseInt(s.substring(i, i + 3)));
            }
        }
        return biggest;
    }
}
