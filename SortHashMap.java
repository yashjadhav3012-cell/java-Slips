import java.util.*;

class SortHashMap {
    public static void main(String[] args) {

        HashMap<Integer, String> hm = new HashMap<>();

        hm.put(103, "Amit");
        hm.put(101, "Rahul");
        hm.put(105, "Sneha");
        hm.put(102, "Priya");
        hm.put(104, "Neha");

        System.out.println("Before Sorting:");
        System.out.println(hm);

        TreeMap<Integer, String> tm = new TreeMap<>(hm);

        System.out.println("After Sorting by Keys:");
        System.out.println(tm);
    }
}
