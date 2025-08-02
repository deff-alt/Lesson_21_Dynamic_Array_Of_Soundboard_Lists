import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        LinkedStack stack = new LinkedStack();

        System.out.println(stack); // EMPTY

        stack.push(5);
        System.out.println(stack); // 5

        stack.push(15);
        System.out.println(stack); // 15 -> 5

        stack.push(25);
        System.out.println(stack); // 25 -> 15 -> 5

        System.out.println(stack.pop()); // 25
        System.out.println(stack); // 15 -> 5

        System.out.println(stack.pop()); // 15
        System.out.println(stack); // 5

        System.out.println(stack.pop()); // 5
        System.out.println(stack); // EMPTY
    }
    public static class Node {
        private int value;
        private Node prev;

        public Node(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        public Node getPrev() {
            return prev;
        }

        /** Связывание узла с предыдущим, т.е. выставление узлу какой узел является к нему предыдущим */
        public void setPrev(Node prev) {
            this.prev = prev;
        }
    }
    public static class LinkedStack {
        private Node tail;
        private int size;

        public void push(int value) {
            Node node = new Node(value);
            if (tail != null) {
                node.setPrev(tail);
            }
            tail = node;
            size++;

        }

        public int pop() {
            if (isEmpty()) {
                throw new IllegalArgumentException("Стек пуст");
            }
            int value = tail.getValue();
            tail = tail.getPrev();
            size--;
            return value;
        }

        public int getSize() {
            return size;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public String toString() {
            if (isEmpty()) {
                return "EMPTY";
            }

            StringBuilder sb = new StringBuilder();
            Node current = tail;
            while (current != null) {
                sb.append(current.getValue());
                if (current.getPrev() != null) {
                    sb.append("->");
                }
                current = current.getPrev();
            }
            return sb.toString();
        }
    }

}
