package easy;

public class FilterEvenNumberAndSquare {
    public static void main(String[] args) {
       DummyData obj = new DummyData();

        obj.list.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x * x)
                .forEach(System.out::println);
    }
}
