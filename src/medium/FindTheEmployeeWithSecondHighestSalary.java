package medium;

import java.util.Comparator;

public class FindTheEmployeeWithSecondHighestSalary {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        Employee emp = obj.employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .distinct()
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No Found"));

        System.out.println(emp.getName() + " " + emp.getId());
    }
}
