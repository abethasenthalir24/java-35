import java.util.ArrayDeque;
import java.util.Deque;

public class RemoveDuplicates {
    public static void main(String[] args) {

        Deque<Integer> dq = new ArrayDeque<>();
        dq.add(1);
        dq.add(2);
        dq.add(2);
        dq.add(3);
        dq.add(4);
        dq.add(4);
        dq.add(5);

        int n = dq.size();

        for (int i = 0; i < n; i++) {
            int current = dq.removeFirst();
            boolean duplicate = false;

            
            for (int j = 0; j < dq.size(); j++) {
                int temp = dq.removeFirst();
                if (temp == current) {
                    duplicate = true;
                }
                dq.addLast(temp);
            }

           
            if (!duplicate) {
                dq.addLast(current);
            }
        }

        System.out.println(dq);
    }
}
