import java.util.ArrayList;
import java.util.List;

public class Main {
    public static String getPermutation(int n, int k) {
        List<Integer> numbers = new ArrayList<>();
        int fact = 1;

        // Populate numbers [1, 2, ..., n] and compute (n - 1)!
        for (int i = 1; i < n; i++) {
            fact *= i;
            numbers.add(i);
        }
        numbers.add(n);

        // Convert to 0-based index
        k--;
        StringBuilder result = new StringBuilder();

        while (!numbers.isEmpty()) {
            int index = k / fact;
            result.append(numbers.get(index));
            numbers.remove(index);

            if (numbers.isEmpty()) {
                break;
            }

            k %= fact;
            fact /= numbers.size();
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(getPermutation(3, 3)); // Output: "213"
        System.out.println(getPermutation(3, 5)); // Output: "312"
    }
}

