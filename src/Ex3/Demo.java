//From a list of employees, sort employees by salary,then by name.

package Ex3;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
                .sorted((emp1, emp2) -> {
                    if (emp1.getSalary() > emp2.getSalary()) {
                        return 1;
                    } else if (emp1.getSalary() < emp2.getSalary()) {
                        return -1;
                    } else {
                        return emp1.getName().compareTo(emp2.getName());
                    }
                })
                .collect(Collectors.toList());

        System.out.println(result);
    }
}
