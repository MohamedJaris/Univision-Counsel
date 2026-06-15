import java.util.HashMap;
import java.util.Map;

public class Hashing {


    public static void main(String[] args) {
        int arr[] = {1, 2, 1, 3, 4, 2, 1, 3};
        int n = arr.length;
        // hash size 0 < num <= 12
        int hash[] = new int[12 + 1];
        for (int i = 0; i < n; i++) {
            hash[arr[i]]++;
        }
        for (int i = 1; i < n; i++) {
            System.out.println(i + " has the frequency of : " + hash[i]);
        }

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        System.out.println(map);
    }
}
