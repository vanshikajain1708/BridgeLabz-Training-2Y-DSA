import java.util.*;

class ZeroSumSubarrays {

    static void findSubarrays(int arr[]) {
        // Map: sum → list of indices
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            // Case 1: sum = 0 → subarray from 0 to i
            if (sum == 0) {
                System.out.println("Subarray: (0 to " + i + ")");
            }

            // Case 2: sum already exists
            if (map.containsKey(sum)) {
                ArrayList<Integer> list = map.get(sum);

                for (int startIndex : list) {
                    System.out.println("Subarray: (" + (startIndex + 1) + " to " + i + ")");
                }
            }

            // Store index
            map.putIfAbsent(sum, new ArrayList<>());
            map.get(sum).add(i);
        }
    }

    public static void main(String[] args) {
        int arr[] = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};

        findSubarrays(arr);
    }
}