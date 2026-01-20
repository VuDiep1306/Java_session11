package exercise01;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        System.out.println("Cac so chan trong danh sach: ");
        numbers.forEach(number -> {
            if (number % 2 == 0) {
                System.out.println(number);
            }
        });
        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Tong tat ca cac so trong danh sach: " + sum);
    }
}
