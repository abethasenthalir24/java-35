import java.util.ArrayDeque;
import java.util.Deque;

public class RemoveMiddle {
    public static void main(String[] args) {

        Deque<Integer> dq = new ArrayDeque<>();
        Deque<Integer> temp = new ArrayDeque<>();

       
        for (int i = 1; i <= 7; i++) {
            dq.add(i);
        }

        int mid = dq.size() / 2;

       
        for (int i = 0; i < mid; i++) {
            temp.addLast(dq.removeFirst());
        }

        dq.removeFirst();


        while (!dq.isEmpty()) {
            temp.addLast(dq.removeFirst());
        }

        System.out.println(temp);
    }
}
