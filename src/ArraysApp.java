import java.util.Arrays;

public class ArraysApp {
    public static void main(String[] args) {
        int[] numbers = { 5, 3, 8, 1, 2 };

        Arrays.sort(numbers);

        System.out.println(Arrays.toString(numbers));

        System.out.println(Arrays.binarySearch(numbers, 3));
        System.out.println(Arrays.binarySearch(numbers, 2));

        // jika nilai di bawah 0 artinya nilai tidak ditemukan
        System.out.println(Arrays.binarySearch(numbers, 10));

        int[] results = Arrays.copyOf(numbers, 3);
        System.out.println(Arrays.toString(results));
    }
}
