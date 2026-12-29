package medium;

public class GetAllUniqueSkills {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        obj.employees.stream()
                .flatMap(x -> x.getSkills().stream())
                .distinct()
                .forEach(System.out::println);

    }
}
