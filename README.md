# Generate All Substrings of a String (Java)

## Problem Description
Given a string `s`, generate and return all possible substrings.

A substring is a contiguous sequence of characters defined by a start index and an end index.

Method signature:

```java
public List<String> allSubstrings(String s)
```

## Example Input / Output
**Example**

**Input:** `"abc"`  
**Output:** `["a", "ab", "abc", "b", "bc", "c"]`

## Approach Explanation (Nested Loop / Substring Generation)
Every substring can be identified by a pair of indices: `(start, end)`.

Use two nested loops:
- The outer loop selects the starting index.
- The inner loop expands the ending index.

For each valid pair, extract the substring using `s.substring(i, j)` and add it to the result list.

This is the standard interview approach because it is simple, correct, and directly maps to the definition of a substring.

## Algorithm Steps
1. Create an empty `List<String>` to store the result.
2. Traverse the string using index `i` from `0` to `s.length() - 1`.
3. For each `i`, traverse index `j` from `i + 1` to `s.length()`.
4. Extract the current substring using `s.substring(i, j)`.
5. Add the substring to the result list.
6. Return the final list.

## Code Implementation
```java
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
```

## Time & Space Complexity
- **Time Complexity:** `O(n^2)` for enumerating all substrings  
  If substring creation cost is included, worst-case complexity becomes `O(n^3)`.
- **Space Complexity:** `O(n^2)` for storing the generated substrings  
  More precisely, there are `n * (n + 1) / 2` substrings.

## Edge Cases Considered
- `null` input -> return an empty list
- Empty string `""` -> return an empty list
- Single character string `"a"` -> return `["a"]`
- Repeated characters like `"aaa"` -> duplicate substrings are included
- Strings with spaces or special characters -> handled normally

## Follow-up Discussion
### How many substrings does a string of length `n` have?
A string of length `n` has:

```text
n * (n + 1) / 2
```

total non-empty substrings.

### How would you generate only unique substrings?
Use a `Set<String>` such as `LinkedHashSet` instead of a `List<String>`.  
This removes duplicates while preserving insertion order if needed.

### How would you optimize using sliding window?
A sliding window is not a natural optimization for generating all substrings because every possible window size and position must still be considered.  
It can help when generating substrings of a fixed length, but not when listing all substrings.

### What if the string is extremely large?
Generating every substring may become impractical because the output size itself is quadratic.  
In that case:
- Stream results instead of storing all of them at once
- Generate only substrings that satisfy a condition
- Use more advanced structures like suffix arrays or suffix trees for substring-related queries

## How to Build and Run (Maven Commands)
Use standard Maven commands from the project root:

```bash
mvn clean compile
mvn test
```

If an executable entry point is added later, it can be run with:

```bash
mvn exec:java -Dexec.mainClass="com.example.App"
```

## Project Structure Overview
Typical Maven layout:

```text
find-all-ssubstrings-of-a-string/
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       └── ... (solution classes)
    └── test
        └── java
            └── ... (unit tests)
```
