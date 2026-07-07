import java.util.*;

public class IntersectionOfArrays {

    public static void intersection(int[] arr1, int[] arr2) {

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        for (int num : arr1) {
            set.add(num);
        }

        for (int num : arr2) {
            if (set.contains(num)) {
                result.add(num);
            }
        }

        System.out.println("Intersection: " + result);
    }

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};

        intersection(arr1, arr2);
    }
}