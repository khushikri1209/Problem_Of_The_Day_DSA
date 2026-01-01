package GFG;

import java.util.ArrayList;

public class J01ArrayDublicates {

    // Approach 1 - using searching
    public static ArrayList<Integer> usingSearch(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        int length = arr.length;
        for (int i = 0; i < length; i++) {
            for (int j = i + 1; j < length; j++) {
                if (arr[i] == arr[j]) {
                    result.add(arr[i]);
                    break;
                }
            }
        }

        return result;
    }

    public static void main(String args[]) {
        ArrayList<Integer> result = new ArrayList<>();
        int[] arr = { 2, 3, 1, 2, 3 };
        result = usingSearch(arr);
        System.out.println(result.toString());

        int[] arr2 = { 3, 1, 2 };
        result = usingSearch(arr2);
        System.out.println(result.toString());
    }
}
