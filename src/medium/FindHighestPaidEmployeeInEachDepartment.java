package medium;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindHighestPaidEmployeeInEachDepartment {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        Map<String, Optional<Employee>> map = obj.employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(
                                Comparator.comparingDouble(Employee::getSalary)
                        )
                ));

        Map<String, Employee> map2 = obj.employees.stream()
                .collect(Collectors.toMap(
                        Employee::getDepartment,
                        Function.identity(),
                        (oldValue, newValue) -> oldValue.getSalary() >= newValue.getSalary() ? oldValue : newValue
                        )
                );

        map.forEach((department, employee) ->
            employee.ifPresent(x -> System.out.println(department + ": " + x.getName() + " " + x.getSalary() ))
        );

        System.out.println("Map2");
        map2.forEach((department, employeeList) ->
                        System.out.println(department + ": " + employeeList.getName() + " - " + employeeList.getSalary())
                );
    }
}
