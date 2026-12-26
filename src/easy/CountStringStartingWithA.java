package easy;

public class CountStringStartingWithA {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        long count = obj.strings.stream().filter(x -> x.startsWith("A")).count();
        System.out.println(count);
    }
}
