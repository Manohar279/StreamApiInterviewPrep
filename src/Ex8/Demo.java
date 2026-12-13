//Convert the list into a comma separated string of employee names.

package Ex8;

import Ex8.Employee;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args){
        List<Ex8.Employee> employees = new ArrayList<>(Arrays.asList(
                new Ex8.Employee("Abhishek", "IT", 50000),
                new Ex8.Employee("Ankit", "IT", 70000),
                new Ex8.Employee("Rahul", "HR", 40000),
                new Ex8.Employee("Tina", "HR", 45000),
                new Ex8.Employee("Esha", "Finance", 60000),
                new Ex8.Employee("Naman", "Finance", 55000),
                new Ex8.Employee("Sachit", "IT", 80000),
                new Ex8.Employee("Pushp", "Marketing", 50000),
                new Employee("Sumit", "Marketing", 52000)
        ));

        String result = employees.stream()
                .map(emp -> emp.getName())
                .collect(Collectors.joining(","));

        System.out.println(result);


    }

}
