//Find the longest string in a list


package practiceProblems;

import java.util.*;

public class Demo5 {
    public static void main(String[] args){
        List<String> list=new ArrayList<>(Arrays.asList("Java","SpringBoot","kafka"));

        Optional<String> result = list.stream()
                .max(Comparator.comparing(elem -> elem.length()));

        System.out.println(result.get());
    }
}
