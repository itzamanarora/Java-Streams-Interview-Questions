package easy;

import java.util.Comparator;

public class Find2ndHighestNumber {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        int secondHighest = obj.duplicateNumbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Not enough unique elements"));

        System.out.println(secondHighest);
    }
}
