package medium;

import java.util.Arrays;
import java.util.List;

public class DummyData {
    List<String> strings = Arrays.asList(
            "Apple",
            "Application",
            "Apply",
            "Banana",
            "Ball",
            "Python",
            "Programming",
            "PostgreSQL",
            "React",
            "Redis",
            "RabbitMQ",
            "Docker",
            "DevOps"
    );

    List<String> names = Arrays.asList(
            "Aman",
            "Rahul",
            "Suhani",
            "Priya",
            "Karan",
            "Vishal",
            "Neha",
            "Rohit",
            "Ankit",
            "Sneha"
    );

    List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20);

    List<Integer> duplicateNumbers = Arrays.asList(
            10, 20, 30, 10, 40, 20, 50,
            30, 60, 70, 40, 80, 90, 50,
            10, 20, 100, 30, 110, 60
    );

    List<String> duplicateStrings = Arrays.asList(
            "Java", "Python", "Spring", "Java",
            "React", "Docker", "Python", "Kafka",
            "Spring", "Java", "Hibernate", "React",
            "AWS", "Docker", "MongoDB", "Kafka",
            "Java", "Spring Boot", "Python", "AWS"
    );

    List<String> duplicateNames = Arrays.asList(
            "Aman", "Rahul", "Suhani", "Priya",
            "Aman", "Karan", "Rahul", "Neha",
            "Suhani", "Vishal", "Priya", "Aman",
            "Rohit", "Neha", "Karan", "Sneha",
            "Rahul", "Suhani", "Ankit", "Priya"
    );

    List<Employee> employees = Arrays.asList(
            new Employee(1, "Aman", "IT", 45000),
            new Employee(2, "Rahul", "HR", 35000),
            new Employee(3, "Suhani", "IT", 60000),
            new Employee(4, "Priya", "Finance", 50000),
            new Employee(5, "Karan", "HR", 40000),
            new Employee(6, "Neha", "IT", 55000),
            new Employee(7, "Vishal", "Finance", 65000),
            new Employee(8, "Rohit", "Sales", 30000),
            new Employee(9, "Sneha", "Sales", 45000),
            new Employee(10, "Ankit", "Finance", 55000),
            new Employee(11, "Pooja", "HR", 42000),
            new Employee(12, "Arjun", "IT", 70000)
    );
}
