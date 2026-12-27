import java.util.*;

class Main {
    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        for(int i = 1; i <= n; i++) {
            deque.offer(i);
        }

        int answer = 0;
        for(int i = 0; i < m; i++) {
            int number = scanner.nextInt();

            while(true) {
                int size = deque.size();
                int target = findIndex(deque, number);

                if(number == deque.peek()) {
                    deque.poll();
                    break;
                } else if (size / 2 >= target) {
                    leftMove(deque);
                    answer++;
                } else {
                    rightMove(deque);
                    answer++;
                }
            }

        }

        System.out.println(answer);
    }

    private static int findIndex(Deque<Integer> deque, int target) {
        int index = 0;
        for(int num : deque) {
            if(num == target) {
                return index;
            }
            index++;
        }
        return -1;
    }

    private static void leftMove(Deque<Integer> deque) {
        deque.offer(deque.poll());
    }

    private static void rightMove(Deque<Integer> deque) {
        deque.push(deque.pollLast());
    }
}