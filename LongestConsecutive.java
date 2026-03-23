import java.util.*;

class LongestConsecutive {

    static int longestConsecutive(int arr[]) {
        HashSet<Integer> set = new HashSet<>();

        // Step 1: Add all elements
        for (int num : arr) {
            set.add(num);
        }

        int longest = 0;

        // Step 2: Find sequences
        for (int num : set) {

            // Check if it's the start
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int count = 1;

                // Count consecutive numbers
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        int arr[] = {100, 4, 200, 1, 3, 2};

        System.out.println("Longest length: " + longestConsecutive(arr));
    }
}
