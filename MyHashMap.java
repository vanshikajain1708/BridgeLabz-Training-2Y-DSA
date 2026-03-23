import java.util.*;

class MyHashMap<K, V> {

    // Node class
    class Node {
        K key;
        V value;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private int size = 10; // bucket size
    private LinkedList<Node>[] buckets;

    // Constructor
    public MyHashMap() {
        buckets = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    // Hash function
    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % size;
    }

    // Put (Insert)
    public void put(K key, V value) {
        int index = getIndex(key);

        for (Node node : buckets[index]) {
            if (node.key.equals(key)) {
                node.value = value; // update
                return;
            }
        }

        buckets[index].add(new Node(key, value));
    }

    // Get (Retrieve)
    public V get(K key) {
        int index = getIndex(key);

        for (Node node : buckets[index]) {
            if (node.key.equals(key)) {
                return node.value;
            }
        }

        return null;
    }

    // Remove (Delete)
    public void remove(K key) {
        int index = getIndex(key);

        Iterator<Node> it = buckets[index].iterator();

        while (it.hasNext()) {
            Node node = it.next();
            if (node.key.equals(key)) {
                it.remove();
                return;
            }
        }
    }

    // Display (for testing)
    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.print("Bucket " + i + ": ");
            for (Node node : buckets[i]) {
                System.out.print("(" + node.key + "," + node.value + ") ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("A", 10);
        map.put("B", 20);
        map.put("C", 30);
        map.put("A", 50); // update

        System.out.println("Value of A: " + map.get("A"));

        map.remove("B");

        map.display();
    }
}
