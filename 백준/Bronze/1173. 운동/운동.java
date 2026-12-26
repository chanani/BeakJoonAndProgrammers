import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt(); // 운동 시간(분)
        int m = scanner.nextInt(); // 최소 맥박 + 초기 맥박
        int M = scanner.nextInt(); // 최대 맥박
        int T = scanner.nextInt(); // 맥박 증가량
        int R = scanner.nextInt(); // 맥박 감소량

        int cur = m;
        int answer = 0;

        while(M - m >= T && N > 0) {
            if(cur + T <= M) {
                cur += T;
                N--;
            } else if(cur - R < m) {
                cur = m;
            } else {
                cur -= R;
            }
            answer++;
        }

        System.out.println(answer == 0 ? -1 : answer);
    }
}