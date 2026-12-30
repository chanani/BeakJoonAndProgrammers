import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[] days = new int[n];

        long answer = 0;
        for(int i = 0; i < n; i++) {
            days[i] = scanner.nextInt();
            if(i < m) {
                answer += days[i];
            }
        }

        long maxPrice = answer;
        for(int i = m; i < n; i++) {
            answer = answer - days[i - m] + days[i];
            maxPrice = Math.max(maxPrice, answer);
        }

        System.out.println(maxPrice);
    }
}