//find all odd numbers and return squares

package practiceProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo1 {
    public static void main(String[] args){
        List<Integer> list=new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8));

        List<Integer> result = list.stream()
                .filter((num) -> num % 2 != 0)
                .map((num) -> num * num)
                .collect(Collectors.toList());

        System.out.println(result);
    }
}
