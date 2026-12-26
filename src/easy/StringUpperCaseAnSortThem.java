package easy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StringUpperCaseAnSortThem {
    public static void main(String[] args) {
        List<String> names = Arrays.asList(
                "Aman",
                "Rahul",
                "Suhani",
                "Priya",
                "Karan",
                "Vishal",
                "Neha",
                "Rohit",
                "Ankit",
                "Sneha"
        );

        names.stream()
                .map(String::toUpperCase)
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);
    }
}
