import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        Deque<Integer> dq = new ArrayDeque<>();

        dq.add(10);
        dq.add(20);
        dq.add(30);
        dq.add(40);

        dq.addFirst(dq.removeLast());

        System.out.println(dq);
    }
}
