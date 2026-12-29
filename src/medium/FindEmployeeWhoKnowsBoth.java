package medium;

import java.util.Comparator;

public class FindEmployeeWhoKnowsBoth {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        obj.employees.stream()
                .filter(employee ->
                        employee.getSkills().contains("Java") &&
                        employee.getSkills().contains("Spring Boot")
                ).forEach( emp ->
                        System.out.println(emp.getName())
                );
    }
}
