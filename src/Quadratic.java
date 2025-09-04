public class Quadratic extends Linear {

    public Quadratic(int size) {
        super(size);
    }
    public void Insert(String word) {
        int collisions = 0;
        int HashIndex = hash(word);
        String collisionInfo = "";

        if (hashtable[HashIndex] == null) // لو المكان فاضي نحط الكلمة على طول
        {
            hashtable[HashIndex] = word;
            collisionCounts[HashIndex] = collisions;// خزن عدد التصادم للكلمة دى
            collisionWith[HashIndex] = "no collisions";
        } else {
            collisionInfo = "with " + hashtable[HashIndex] + " at " + HashIndex;
            int i = 1;
            collisions = 1;
            boolean inserted = false;

            while (i < size) {

                int newIndex = (HashIndex + (i * i)) % size; // الشرط
                if (hashtable[newIndex] != null) {
                    collisionInfo += " and " + hashtable[newIndex] + " at " + newIndex;
                    i++;
                    collisions++;
                }
                if (hashtable[newIndex] == null) //المكان فاضى
                {
                    hashtable[newIndex] = word;
                    collisionCounts[newIndex] = collisions;
                    collisionWith[newIndex] = collisionInfo;
                    inserted = true;
                    break;
                }
            }
            boolean foundEmpty = false;
            for (int x = 0; x < hashtable.length; x++) {
                if (hashtable[x] == null) {
                    foundEmpty = true;// اعرف السبب ان مفيش مكان فى ال hashtable ولا فى الاضافة
                }
            }
// بعد ماسرش على كل الجدول
            if (!inserted) {
                if (foundEmpty) {
                    System.out.println("There is space, but cannot insert '" + word + "' due to probing failure.");
                } else {
                    System.out.println("Hashtable is full. Cannot insert '" + word + "'.");
                }
            }
        }
    }
}