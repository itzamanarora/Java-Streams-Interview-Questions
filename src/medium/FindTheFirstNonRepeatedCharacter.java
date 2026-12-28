package medium;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FindTheFirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String value = "Programming";
        Map<Character, Long> map =
                value.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                k -> k,
                                LinkedHashMap::new,
                                Collectors.counting()
                        ));

        Character ans = map.entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No non-repeated elements found in the String."));

        System.out.println(ans);
    }
}
