package medium;

public class FindEmployeeWith3Skills {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        obj.employees.stream()
                .filter(employee ->
                        employee.getSkills().size() >= 3)
                .forEach(employee -> System.out.println(employee.getName()));
    }
}
