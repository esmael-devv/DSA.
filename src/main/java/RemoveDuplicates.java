import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String str = "progressiveness";
        String ch = removeDuplicates(str);
        System.out.println("removed duplicates " + ch);
    }

    public static String removeDuplicates(String str) {
        Set<Character> res = new LinkedHashSet<>();
        for(char c : str.toCharArray()) {
            if(!res.contains(c)) {
                res.add(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch : res){
            sb.append(ch);
        }
        return sb.toString();
    }
}
