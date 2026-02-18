package EX_27_Framework.QUEUE;

import java.util.ArrayDeque;
import java.util.Deque;

public class Lab83_ArrayDeque {
    public static void main(String[] args) {
        Deque<Integer> deck = new ArrayDeque();
        deck.push(5);
        deck.push(1);
        System.out.println(deck);
    }
}
