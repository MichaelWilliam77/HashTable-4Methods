public class DoubleHashing extends Linear {
    public DoubleHashing(int size) {
        super(size);
    }

    public int hash2(String s) {
        s = s.toLowerCase();
        int b = 31;// هو كدا
        long m = 1_000_000_009;//اكبر عدد اولى
        long h = 0;
        for (int i = 0; i < s.length(); i++) //من اول حرف لاخر حرف
        {
            h = (h * b + s.charAt(i)) % m;// تحسب الهاش بتاع الكلمة
        }// m%   عشان الناتج ميكبرش عن المدى بتاعها ويضرب ابرور
        return (int) (97 - (h % 97));
    }

    @Override
    public void Insert(String word) {
        int HashIndex = hash(word);
        int h2 = hash2(word); //steps
        int collisions = 0;
        String collisionInfo = "";
        // Print h2
        System.out.println(" → h2 (for double hashing): " + h2);

        if (hashtable[HashIndex] == null) {
            hashtable[HashIndex] = word;
            collisionCounts[HashIndex] = collisions;// خزن عدد التصادم للكلمة دى
            collisionWith[HashIndex] = "no collisions";
        } else {
            collisionInfo = "with " + hashtable[HashIndex] + " at " + HashIndex;
            collisions = 1;
            int i = 1;

            while (i < size) {

                int newIndex = (HashIndex + i * h2) % size;

                if (hashtable[newIndex] == null) {
                    hashtable[newIndex] = word;
                    collisionCounts[newIndex] = collisions;
                    collisionWith[newIndex] = collisionInfo;
                    return;
                }

                collisionInfo += " and " + hashtable[newIndex] + " at " + newIndex;
                i++;
                collisions++;
            }

            System.out.println("Cannot insert '" + word + "' - table full");
        }
    }
}