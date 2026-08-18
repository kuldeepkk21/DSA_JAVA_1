import java.util.*;
import java.util.stream.IntStream;

public class Array {
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String nol = sc.nextLine();
        System.out.println(nol);
        int[] aray = new int[n];
        for(int i = 0; i < n; i++){
            System.out.println("enter a number");
            int num = sc.nextInt();
            aray[i] = num;
        }

        System.out.println(Arrays.toString(aray));

        int[] arr = {1,2,3,4,5,6};
        int[] newArr = Arrays.stream(arr).filter(val -> val != 3).toArray();
        System.out.println(Arrays.toString(newArr));

        int[] sliced = Arrays.copyOfRange(arr, 2, 5);
        System.out.println(Arrays.toString(sliced));

        int[] sliced2 = Arrays.stream(arr, 2, 5).toArray();
        System.out.println(Arrays.toString(sliced2));

        int start = 1;
        int end = 4;
        int[] sliced3 = new int[end - start];
        // System.arraycopy(source, sourcePos, dest, destPos, length)
        System.arraycopy(arr, start, sliced3, 0, end - start);
        System.out.println(Arrays.toString(sliced3));

        int[] original = {1, 2, 3, 4, 5};
        int indexToRemove = 2; // Removes '3'
        int[] target = new int[original.length - 1];
        // Copy elements before the index
        System.arraycopy(original, 0, target, 0, indexToRemove);
        // Best Performance
        // Copy elements after the index
        System.arraycopy(original, indexToRemove + 1, target, indexToRemove, original.length - indexToRemove - 1);
        System.out.println(Arrays.toString(target)); // [1, 2, 4, 5]

        int[] numbers = {10, 20, 30, 40, 50};
        int deleteIndex = 2; // Target to remove: 30
        // Shift elements to the left, starting from the deletion target
        for (int i = deleteIndex; i < numbers.length - 1; i++) {
            numbers[i] = numbers[i + 1];
        }
        // Set the last element to 0 (or null for Objects) to clear the duplicate tail
        numbers[numbers.length - 1] = 0;
        System.out.println(Arrays.toString(numbers));
        // Output: [10, 20, 40, 50, 0]

        String[] name = {"sonu", "kelly", "simran"};
        ArrayList<String> list = new ArrayList<>(Arrays.asList(name));
        list.remove(2);
        name = list.toArray(new String[0]);
        System.out.println(Arrays.toString(name));

        char[] chars = new char[20];
        System.out.println(chars.length);

        int[] arrCopy = arr;
        for (int i = 0; i < arrCopy.length; i++) {
            System.out.print((arrCopy[i]*2) + " ");
            System.out.println("k");
        }
        float[] arr2 = {1, 3, 4, 5.7f};
        for (float i : arr2) {
            System.out.println(i);
        }
        System.out.println();

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        arr[5] = 8;
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println(arr.length);
        for (String s : name) {
            System.out.print(s + " ");
        }
    }
}

