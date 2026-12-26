package easy;

public class RemoveDuplicates {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        obj.duplicateNames.stream().distinct().forEach(System.out::println);
    }
}
