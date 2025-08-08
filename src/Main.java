import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
public class Main {
    public static void main(String[] args) {
//        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);
//        List<Integer> evenNumbers = numbers.stream()
//                .filter(n-> n % 2 == 0)
//                .collect(Collectors.toList());
//        System.out.println(evenNumbers);


        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "Developers"),
                new Employee("Bob", "Testers"),
                new Employee("Charlie", "Developers")
        );

        List<String> developers = employees.stream()
                .filter(e -> e.getRole().equals("Developers"))
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println(developers);
        System.out.println(employees);

        List<String> words = Arrays.asList("Apple","Ball","Ant","Bat");
        long count = words.stream()
                .filter(w->w.startsWith("A"))
                .count();
        System.out.println(count);

        List<Integer> list = Arrays.asList(1,2,2,3,3,3,4);
        List<Integer> unique = list.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(unique);

        List<Employee> sorted = employees.stream()
                .sorted(Comparator.comparing(Employee::getRole))
                .collect(Collectors.toList());
        System.out.println(sorted);
    }
}