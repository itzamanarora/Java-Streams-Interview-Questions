package medium;

import java.util.Map;
import java.util.stream.Collectors;

public class MapWithNameAndAddTheirSalary {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        Map<String, Double> map = obj.employees.stream()
                .collect(Collectors.toMap(
                        Employee::getName,
                        Employee::getSalary,
                        (oldValue, newValue) -> oldValue + newValue
                ));

        map.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}
