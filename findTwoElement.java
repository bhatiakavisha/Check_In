// Given an unsorted array arr[] of size n, containing elements from the range 1 to n,
// it is known that one number in this range is missing, and another number occurs twice
// in the array, find both the duplicate number and the missing number.

class Solution {
    int[] findTwoElement(int[] arr, int n) {
        int[] result = new int[2]; // result[0] = repeating, result[1] = missing

        // Step 1: Use the array as a hash by marking visited indices as negative
        for (int i = 0; i < n; i++) {
            int index = Math.abs(arr[i]) - 1; // get correct index (0-based)
            if (arr[index] < 0) {
                result[0] = Math.abs(arr[i]); // found the duplicate
            } else {
                arr[index] = -arr[index];
            }
        }

        // Step 2: The index with positive value corresponds to the missing number
        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                result[1] = i + 1; // missing number
                break;
            }
        }

        return result;
    }
}
