package easy;

import java.util.stream.Collectors;

public class JoinStrings {
    public static void main(String[] args) {
        DummyData obj = new DummyData();

        String list = obj.strings.stream().collect(Collectors.joining(", " , "[", "]"));
        System.out.println(list);
    }
}
