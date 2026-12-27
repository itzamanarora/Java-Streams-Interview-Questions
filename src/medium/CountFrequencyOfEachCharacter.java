package medium;

import java.util.Map;
import java.util.stream.Collectors;

public class CountFrequencyOfEachCharacter {

    public static void main(String[] args) {

        String value = "Programming";

        Map<Character, Long> map = value.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c,
                        Collectors.counting()
                ));

        map.forEach((key, count) ->
                System.out.println(key + ": " + count));

    }
}
