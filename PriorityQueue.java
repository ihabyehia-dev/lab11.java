package lab9;

public class PriorityQueue extends LinkedList {

    void enqueue(int value) {
        if (isEmpty() || value >= rear.data) {
            super.addLast(value);
            return;
        }
        Node node = new Node(value);
        if (value < front.data) {
            node.next = front;
            front = node;
            return;
        }
        Node previous = front;
        while (previous.next.data <= value) {
            previous = previous.next;
        }
        node.next = previous.next;
        previous.next = node;
    }

    @Override
    public void addLast(int value) {
        enqueue(value);
    }

    public int dequeue() {
        return removeFirst();
    }

    public int peek() {
        return isEmpty() ? -1 : front.data;
    }

    @Override
    public void display() {
        System.out.print("The elements of the queue: ");
        super.display();
    }

    public boolean removeElement(int value) {
        if (isEmpty()) return false;
        if (front.data == value) {
            removeFirst();
            return true;
        }
        Node previous = front;
        while (previous.next != null && previous.next.data < value) {
            previous = previous.next;
        }
        if (previous.next == null || previous.next.data != value) return false;
        if (previous.next == rear) rear = previous;
        previous.next = previous.next.next;
        return true;
    }

    public int maxElement() {
        return isEmpty() ? -1 : rear.data;
    }

    public int removeLowestPriority() {
        if (isEmpty()) return -1;
        if (front == rear) return removeFirst();
        Node previous = front;
        while (previous.next != rear) previous = previous.next;
        int value = rear.data;
        previous.next = null;
        rear = previous;
        return value;
    }

    void merge(PriorityQueue other) {
        if (other.isEmpty()) return;
        LinkedList merged = new LinkedList();
        Node left = front;
        Node right = other.front;
        while (left != null && right != null) {
            if (left.data <= right.data) {
                merged.addLast(left.data);
                left = left.next;
            } else {
                merged.addLast(right.data);
                right = right.next;
            }
        }
        for (Node rest = left != null ? left : right; rest != null; rest = rest.next) {
            merged.addLast(rest.data);
        }
        front = merged.front;
        rear = merged.rear;
    }

    void removeDuplicates() {
        for (Node node = front; node != null; node = node.next) {
            while (node.next != null && node.next.data == node.data) {
                node.next = node.next.next;
            }
            if (node.next == null) rear = node;
        }
    }
}
