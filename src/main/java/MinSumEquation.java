import java.util.*;
public class MinSumEquation {
//    /*
//     * Complete the 'getMinSum' function below.
//     *
//     * The function is expected to return an INTEGER_ARRAY.
//     * The function accepts following parameters:
//     *  1. INTEGER_ARRAY arr
//     *  2. INTEGER_ARRAY query
//     *  3. INTEGER k
//     */
    public static List<Integer> getMinSum(List<Integer> arr, List<Integer> query, int k) {
        int n = arr.size();
        List<Integer> result = new ArrayList<>();

        for (int z : query) {
            int minSum = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                int x = arr.get(i);
                for (int j = 0; j < n; j++) {
                    int y = arr.get(j);

                    int maxA = (x == 0) ? 0 : z / x;

                    for (int a = 0; a <= maxA; a++) {
                        int remaining = z - a * x;

                        if (y == 0) {
                            if (remaining == 0) {
                                minSum = Math.min(minSum, a);
                            }
                            continue;
                        }

                        if (remaining % y != 0) continue;

                        int b = remaining / y;
                        if (b < 0) continue;

                        minSum = Math.min(minSum, a + b);
                    }
                }
            }

            result.add(minSum <= k ? minSum : -1);
        }

        return result;
    }

    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(2, 5, 1);
        List<Integer> query = Arrays.asList(8, 4, 3);
        int k = 3;

        List<Integer> result = getMinSum(arr, query, k);
        System.out.println(result);  // Output: [3, 2, 2]

//        List<String> names = List.of("Alice", "Bob", "Charlie");
//        names.stream().forEach(System.out::println);
//        String[] fruits = {"Apple", "Banana", "Mango"};
//        Arrays.stream(fruits).forEach(System.out::println);

//        Stream.of("java", "python", "c#").forEach(System.out::println);
//        Stream.iterate(1, n-> n+1).limit(10).forEach(System.out::println);
//        List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);
//        numbers.stream().filter(num -> num % 2 == 0).forEach(System.out::println);

//        List<String> str = List.of("java", "c++", "asp.net", "javascript");
//        str.stream().map(String::toUpperCase).collect(Collectors.toList()).forEach(System.out::println);
//        String str = List.of("java", "c++", "asp.net", "javascript")
//                .stream()
//                .collect(Collectors.joining(""));
//        System.out.println(str);
    }

}
