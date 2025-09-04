public class SeparateChain extends Linear {
    private Node[] Nodetable;

    public static class Node {
        String word;
        Node next;

        Node(String word) {
            this.word = word;
            this.next = null;
        }
    }

    public SeparateChain(int size) {
        super(size);  // initialize collisionCounts from Linear
        Nodetable = new Node[size];
    }
    @Override
    public void Insert(String word) {
        int index = hash(word);
        Node newNode = new Node(word);

        if (Nodetable[index] == null) {
            Nodetable[index] = newNode;
        } else {
            collisionCounts[index]++;
            Node current = Nodetable[index];
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }
@Override
    public void display() {
        System.out.println("Hashtable Contents (Separate Chaining):");

        for (int i = 0; i < size; i++) {
            if (Nodetable[i] != null) {
                System.out.print(i + ": ");
                Node current = Nodetable[i];
                while (current != null) {
                    System.out.print(current.word + " -> ");
                    current = current.next;
                }
                System.out.println("null (collisions: " + collisionCounts[i] + ")");
            }//  else {System.out.println(i + ": null (collisions: 0)");}
        }
    }
}