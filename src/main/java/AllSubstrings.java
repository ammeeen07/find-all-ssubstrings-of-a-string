import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for generating all contiguous substrings of a string.
 */
public class AllSubstrings {

    /**
     * Generates all non-empty substrings of the input string in left-to-right order.
     *
     * @param s the input string
     * @return a list containing all generated substrings
     */
    public List<String> allSubstrings(String s) {
        List<String> result = new ArrayList<>();

        if (s == null || s.isEmpty()) {
            return result;
        }

        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                result.add(s.substring(i, j));
            }
        }

        return result;
    }
}
