import java.io.File;
import java.util.Scanner;

// Reads and normalizes words from a file

public static String[] readWordsFromFile(String filename) {
    String[] words = new String[1000];
    int index = 0;

    try {
        Scanner SC = new Scanner(new File(filename));
        while (SC.hasNextLine() && index < words.length) {
            String word = SC.nextLine().trim(); // Normalize
            if (!word.isEmpty()) {
                words[index++] = word;
            }
        }
        SC.close();
    } catch (FileNotFoundException e) {
        System.out.println("File not found: " + filename);
    }

    // Return only the filled part of the array
    String[] result = new String[index];
    for (int i = 0; i < index; i++) {
        result[i] = words[i];
    }
    return result;
}

        // calculate total collisions
        public static int totalCollisions(Linear table) {
            int sum = 0;
            for (int count : table.collisionCounts) {
                sum += count;
            }
            return sum;
        }

        public static void main(String[] args) {
            int tableSize = 52;

            // Create hash table objects
            Linear linear = new Linear(tableSize);
            Quadratic quadratic = new Quadratic(tableSize);
            DoubleHashing doubleHash = new DoubleHashing(tableSize);
            SeparateChain chain = new SeparateChain(tableSize);

            String[] words = readWordsFromFile("words.txt");

            // insert words read from the file
            for (String word : words) {
                int h1 = linear.hash(word); // calculate hash value to print
                System.out.println("Inserting: " + word + " → h1: " + h1); // print hash value

                linear.Insert(word);
                quadratic.Insert(word);
                doubleHash.Insert(word);
                chain.Insert(word);
            }

            // Display results
            System.out.println("\n=== Linear Hashing ===");
            linear.display();
            System.out.println("Total collisions: " + totalCollisions(linear));

            System.out.println("\n=== Quadratic Hashing ===");
            quadratic.display();
            System.out.println("Total collisions: " + totalCollisions(quadratic));

            System.out.println("\n=== Double Hashing ===");
            doubleHash.display();
            System.out.println("Total collisions: " + totalCollisions(doubleHash));

            System.out.println("\n=== Separate Chain ===");
            chain.display();
            System.out.println("Total collisions: " + totalCollisions(chain));
        }