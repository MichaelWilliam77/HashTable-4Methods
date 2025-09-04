public class Linear {

    public int size;
    public String[] hashtable;
    public int[] collisionCounts;
    public String[] collisionWith;

    public Linear(int size) {
        this.size = size;
        hashtable = new String[size];
        collisionCounts = new int[size];
        collisionWith = new String[size];
    }

    public int hash(String s) {
        s = s.toLowerCase();
        int b = 31;// هو كدا
        long m = 1_000_000_009;//اكبر عدد اولى
        long h = 0;
        for (int i = 0; i < s.length(); i++) //من اول حرف لاخر حرف
        {
            h = (h * b + s.charAt(i)) % m;// تحسب الهاش بتاع الكلمة
        }// m%   عشان الناتج ميكبرش عن المدى بتاعها ويضرب ابرور
        return (int) (h % size);
    }

    public void Insert(String word) {
        int collisions = 0;
        int HashIndex = hash(word);
        String collisionInfo = "";

        if (hashtable[HashIndex] == null) {
            hashtable[HashIndex] = word;
            collisionCounts[HashIndex] = collisions;// خزن عدد التصادم للكلمة دى
            collisionWith[HashIndex] = "no collisions";
        } else {
            collisionInfo = "with " + hashtable[HashIndex] + " at " + HashIndex;
            int i = 1;
            collisions =1;
            while (hashtable[(HashIndex + i) % size] != null)     //كدا يدور على الامكان كلها circular array
            {
                collisionInfo += " and " + hashtable[(HashIndex + i) % size] + " at " + ((HashIndex + i) % size);
                i++;
                collisions++;
                if (i == size) {
                    System.out.println("Hashtable is full. Cannot insert '" + word + "'.");
                    return;
                }
            }

            hashtable[(HashIndex + i) % size] = word; //  نحط الداتا لما نلاقي مكان فاضي
            collisionCounts[(HashIndex + i) % size] = collisions;
            collisionWith[(HashIndex + i) % size] = collisionInfo;
        }
    }

    public void display()
    //اطبع المكان بعدد ال collisions
    {
        System.out.println("Hashtable Contents:");
        for (int i = 0; i < hashtable.length; i++) {
            if (hashtable[i] != null) {
                System.out.println(i + ": " + hashtable[i] + " (collisions: " + collisionWith[i] + ")");
            }
//             else {
//                System.out.println(i + ": null");
//            }
        }
    }
}