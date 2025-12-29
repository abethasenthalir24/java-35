import java.util.ArrayDeque;
import java.util.List;

public class DeleteMiddleFromDeque {

    public static void main(String[] args) {

        ArrayDeque<Integer> deque = new ArrayDeque<>(List.of(1, 2, 3, 4, 5));

        int size = deque.size();
        int middle = size / 2;

   
        for (int i = 0; i < middle; i++) {
            deque.addLast(deque.removeFirst());
        }

      
        deque.removeFirst();

    
        for (int i = 0; i < size - middle - 1; i++) {
            deque.addLast(deque.removeFirst());
        }

        System.out.println(deque); 
    }
}
