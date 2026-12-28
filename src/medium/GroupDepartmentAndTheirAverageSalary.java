package medium;

import java.util.Map;
import java.util.stream.Collectors;

public class GroupDepartmentAndTheirAverageSalary {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        Map<String, Double> map =
                obj.employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)
                        ));

        map.forEach((key, value) ->
                System.out.println(key + ": " + value));
    }
}
