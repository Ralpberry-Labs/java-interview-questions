package interview;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/** Stream API questions on a small employee list. */
public final class Streams {
    private Streams() {}

    public record Employee(String name, String dept, double salary) {}

    public static Map<String, Double> averageSalaryByDept(List<Employee> es) {
        return es.stream().collect(Collectors.groupingBy(Employee::dept, Collectors.averagingDouble(Employee::salary)));
    }

    /** Second-highest distinct salary, if any. */
    public static Optional<Double> secondHighestSalary(List<Employee> es) {
        return es.stream().map(Employee::salary).distinct()
                .sorted(Comparator.reverseOrder()).skip(1).findFirst();
    }

    public static Map<String, Optional<Employee>> topEarnerByDept(List<Employee> es) {
        return es.stream().collect(Collectors.groupingBy(Employee::dept,
                Collectors.maxBy(Comparator.comparingDouble(Employee::salary))));
    }

    public static Map<Boolean, List<String>> partitionBySalary(List<Employee> es, double threshold) {
        return es.stream().collect(Collectors.partitioningBy(e -> e.salary() >= threshold,
                Collectors.mapping(Employee::name, Collectors.toList())));
    }

    public static String namesJoined(List<Employee> es) {
        return es.stream().map(Employee::name).sorted().collect(Collectors.joining(", ", "[", "]"));
    }
}
