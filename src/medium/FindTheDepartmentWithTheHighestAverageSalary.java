package medium;

import java.util.Map;
import java.util.stream.Collectors;

public class FindTheDepartmentWithTheHighestAverageSalary {
    public static void main(String[] args) {
        DummyData obj = new DummyData();
        Map<String, Double> map = obj.employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ));

       map.entrySet().stream()
               .max(Map.Entry.comparingByValue())
               .ifPresent(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }
}
