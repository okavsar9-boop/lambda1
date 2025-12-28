import java.util.Arrays;
import java.util.Random;

class MinMaxArray {
    public static void main(String[] args) {

        int[] numbers = new Random().ints(10, 1, 101).toArray();

        System.out.print("Array contents: ");
        Arrays.stream(numbers).forEach(n -> System.out.print(n + " "));
        System.out.println();

        int min = Arrays.stream(numbers).min().orElse(-1);
        int max = Arrays.stream(numbers).max().orElse(-1);

        System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);
    }
}