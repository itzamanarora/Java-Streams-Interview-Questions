package medium;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SplitEmployeesIntoAge {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        Map<Boolean, List<Employee>> map = obj.employees.stream()
                .collect(Collectors.partitioningBy(
                        x -> x.getAge() <= 30
                ));

        map.forEach((key, value) -> {
            System.out.println(key ? "Age <= 30" : "Age > 30");
            value.forEach(employee ->
                    System.out.println(employee.getName() + ": " + employee.getAge()));
        });
    }
}
