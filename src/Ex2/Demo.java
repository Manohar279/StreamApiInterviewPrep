//From a list of employees,find the top 2 highest paid employees

package Ex2;

import java.util.*;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>(Arrays.asList(
                new Employee("Abhishek", "IT", 50000),
                new Employee("Ankit", "IT", 70000),
                new Employee("Rahul", "HR", 40000),
                new Employee("Tina", "HR", 45000),
                new Employee("Esha", "Finance", 60000),
                new Employee("Naman", "Finance", 55000),
                new Employee("Sachit", "IT", 80000),
                new Employee("Pushp", "Marketing", 50000),
                new Employee("Sumit", "Marketing", 52000)
        ));

        List<Employee> result = employees.stream()
                .sorted(Comparator.comparingInt(emp -> -1 * emp.getSalary()))
                .limit(2)
                .collect(Collectors.toList());


        System.out.println(result);
    }
}
