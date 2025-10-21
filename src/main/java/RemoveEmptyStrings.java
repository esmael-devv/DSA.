import java.util.ArrayList;
import java.util.Arrays;

public class RemoveEmptyStrings {
    public static void main(String[] args) {
        String[] input = {"Apple", "", "Banana", " ", "Cherry", "", "Date"};

        // Remove empty and whitespace-only strings
        ArrayList<String> resultList = new ArrayList<>();
        for (String str : input) {
            if (str != null && !str.trim().isEmpty()) {
                resultList.add(str);
            }
        }

        // Convert back to array (optional)
        String[] resultArray = resultList.toArray(new String[0]);

        // Output the result
        System.out.println("After removing empty strings:");
        System.out.println(Arrays.toString(resultArray));
    }
}
