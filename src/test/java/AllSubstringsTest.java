import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AllSubstringsTest {

    private final AllSubstrings allSubstrings = new AllSubstrings();

    @Test
    @DisplayName("Should generate all substrings for a simple input")
    void shouldGenerateAllSubstringsForSimpleInput() {
        assertEquals(
                List.of("a", "ab", "abc", "b", "bc", "c"),
                allSubstrings.allSubstrings("abc")
        );
    }

    @Test
    @DisplayName("Should return empty list for null input")
    void shouldReturnEmptyListForNullInput() {
        assertTrue(allSubstrings.allSubstrings(null).isEmpty());
    }

    @Test
    @DisplayName("Should return empty list for empty input")
    void shouldReturnEmptyListForEmptyInput() {
        assertTrue(allSubstrings.allSubstrings("").isEmpty());
    }

    @Test
    @DisplayName("Should handle single character input")
    void shouldHandleSingleCharacterInput() {
        assertEquals(List.of("x"), allSubstrings.allSubstrings("x"));
    }

    @Test
    @DisplayName("Should include duplicate substrings when characters repeat")
    void shouldIncludeDuplicateSubstringsWhenCharactersRepeat() {
        assertEquals(
                List.of("a", "aa", "a"),
                allSubstrings.allSubstrings("aa")
        );
    }

    @Test
    @DisplayName("Should preserve spaces and special characters")
    void shouldPreserveSpacesAndSpecialCharacters() {
        assertEquals(
                List.of("a", "a ", "a b", " ", " b", "b"),
                allSubstrings.allSubstrings("a b")
        );
    }
}
