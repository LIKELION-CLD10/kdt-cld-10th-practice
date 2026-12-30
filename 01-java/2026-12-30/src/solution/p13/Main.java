package solution.p13;

public class Main {
    public static void main(String[] args) {
        int minPaid = 3000, junPaid = 9000;

        // 둘이 낸 12000원을 반으로 나누면 한 사람 몫은 6000원이에요.
        int share = (minPaid + junPaid) / 2;

        // 민은 3000원만 냈으니 자기 몫에서 부족한 6000 - 3000 = 3000원을 준에게 보내요.
        // 준이 더 적게 냈다면 반대로 계산하고, 둘이 똑같이 냈다면 정산이 끝나요.
        if (minPaid < share) System.out.println("민 → 준 " + (share - minPaid) + "원");
        else if (junPaid < share) System.out.println("준 → 민 " + (share - junPaid) + "원");
        else System.out.println("정산 완료");
    }
}
