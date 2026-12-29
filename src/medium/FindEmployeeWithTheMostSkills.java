package medium;

import java.util.Comparator;

public class FindEmployeeWithTheMostSkills {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        Employee result = obj.employees.stream()
                .max(Comparator.comparing(employee -> employee.getSkills().size()))
                .orElseThrow(() -> new IllegalArgumentException("No maximum skills size found!"));

        System.out.println(result.getName());
    }
}
