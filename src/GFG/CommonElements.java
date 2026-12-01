package GFG;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class CommonElements {

    public static void main(String[] args) {

        int a[] = {3, 4, 2, 2, 4};
        int b[] = {3,2,2,7};
        CommonElements elements = new CommonElements();
        ArrayList<Integer> integers = elements.commonElements(a, b);
        System.out.println(integers);

    }
    public static ArrayList<Integer> commonElements(int a[], int b[]) {
        // code here

        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();

        for (int num : a) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int num : b) {
            if (map.getOrDefault(num, 0) > 0) {
                list.add(num);
                map.put(num, map.get(num) - 1);
            }
        }

        Collections.sort(list);
        return list;
    }
}
