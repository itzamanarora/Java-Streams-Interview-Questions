package easy;

public class MaxAndMin {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        int min = obj.list.stream().min(Integer::compareTo).orElseThrow(() -> new IllegalArgumentException("List is empty"));
        int max = obj.list.stream().max(Integer::compareTo).orElseThrow(() -> new IllegalArgumentException("List is empty"));

        System.out.println("Max: "+ max + ", Min: " + min);
    }
}
