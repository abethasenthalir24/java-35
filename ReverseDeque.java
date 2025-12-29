import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseDeque {

    static void reverse(Deque<Integer> dq) {
        if (dq.isEmpty()) {
            return;
        }

        int first = dq.removeFirst();
        reverse(dq);                  
        dq.addLast(first);           
    }

    public static void main(String[] args) {
        Deque<Integer> dq = new ArrayDeque<>();

        dq.add(1);
        dq.add(2);
        dq.add(3);
        dq.add(4);

        reverse(dq);

        System.out.println(dq);
    }
}
