package easy;

import java.util.Comparator;

public class StringUpperCaseAnSortThem {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        obj.names.stream()
                .map(String::toUpperCase)
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);
    }
}
