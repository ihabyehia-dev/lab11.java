package lab9;

public class PriorityQueueTest {
    public static void main(String[] args) {
        PriorityQueue queue = new PriorityQueue();
        assert queue.isEmpty();
        assert !queue.removeElement(1);
        queue.removeDuplicates();
        queue.enqueue(3);
        queue.enqueue(1);
        queue.addLast(2);
        queue.enqueue(2);
        queue.enqueue(4);
        assert !queue.removeElement(5);
        assert queue.removeElement(4);
        assert queue.maxElement() == 3;
        assert queue.removeElement(2);
        assert queue.removeElement(1);
        PriorityQueue other = new PriorityQueue();
        other.enqueue(3);
        other.enqueue(1);
        queue.merge(other);
        queue.merge(queue);
        assert other.dequeue() == 1 && other.dequeue() == 3 && other.isEmpty();
        assert queue.dequeue() == 1 && queue.peek() == 1;
        queue.removeDuplicates();
        assert queue.removeLowestPriority() == 3;
        assert queue.dequeue() == 1;
        assert queue.removeLowestPriority() == 2 && queue.isEmpty();
        assert queue.peek() == -1 && queue.maxElement() == -1;
        System.out.println("Priority queue checks passed.");
    }
}
