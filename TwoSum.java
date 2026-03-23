import java.util.*;

class TwoSum {

    static int[] twoSum(int arr[], int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            // Check if complement exists
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            // Store current element with index
            map.put(arr[i], i);
        }

        return new int[]{-1, -1}; // if no solution
    }

    public static void main(String[] args) {
        int arr[] = {2, 7, 11, 15};
        int target = 9;

        int result[] = twoSum(arr, target);

        System.out.println("Indices: " + result[0] + ", " + result[1]);
    }
}
