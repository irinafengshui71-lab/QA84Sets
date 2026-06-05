import java.util.LinkedHashSet;

public class MainSetMethods {
    public static void main(String[] args){
        LinkedHashSet<String> set = new LinkedHashSet<>();
        set.add("banana");
        set.add("kiwi");
        set.add("grape");
        set.add("apple");
        set.add("orange");
        set.add("lemon");
        System.out.println(set);
        boolean res = set.contains("lemon");  //ergebnis true oder fals
        System.out.println(res);
        System.out.println(set.size());    // zählt objekte
        set.remove("orange");         //macht aus der liste weg
        System.out.println(set);

        Object[] ar = set.toArray();
        for (String s: set){
            System.out.println(s);
            }
        for (int i = ar.length -1; i>=0;i--){
            System.out.print(ar[i] + " ");
        }
        }

    }






//-> set [banana, kiwi, grape, apple, orange, lemon]

//   0         1      2    3      4        5
//->set-> toArray [banana] [kiwi][grape][apple][orange][lemon]
