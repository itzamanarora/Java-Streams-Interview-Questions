package medium;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicateCitiesInAList {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        Set<String> set = new HashSet<>();

        Set<String> duplicate = obj.cities.stream()
                .filter( x -> !set.add(x))
                .collect(Collectors.toSet());

        System.out.println(duplicate);
    }
}
