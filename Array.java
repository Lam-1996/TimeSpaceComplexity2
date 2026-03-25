public class Array {
    public static int[] copyArray(int[] arr) {

        // Time Complexity: O(n)→ loop through all elements

        // Space Complexity: O(n) → new array of size n created

        int[] newArr = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        return newArr;
    }
}