package easy;

import java.util.Arrays;
import java.util.List;

public class MaxAndMin {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20);

        int min = list.stream().min(Integer::compareTo).orElseThrow(() -> new IllegalArgumentException("List is empty"));
        int max = list.stream().max(Integer::compareTo).orElseThrow(() -> new IllegalArgumentException("List is empty"));

        System.out.println("Max: "+ max + ", Min: " + min);
    }
}
