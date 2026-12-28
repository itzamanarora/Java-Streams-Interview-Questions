package medium;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindTheSecondHighestPaidEmployeeInEachDepartment {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        Map<String, List<Employee>> map = obj.employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment
                ));

        map.forEach((department, employee) -> {
            employee.stream()
                    .sorted(
                            Comparator.comparingDouble(Employee::getSalary).reversed()
                    ).skip(1)
                    .findFirst().ifPresent(x -> System.out.println(x.getDepartment() + ": " + x.getSalary()));
        });
    }
}
