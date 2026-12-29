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
            new Employee(1, "Aman", "IT", 45000,
                    Arrays.asList("Java", "Spring Boot", "MySQL")),

            new Employee(2, "Rahul", "IT", 50000,
                    Arrays.asList("Java", "Docker", "Kafka", "Spring Boot")),

            new Employee(3, "Suhani", "HR", 35000,
                    Arrays.asList("Excel", "Communication", "Recruitment")),

            new Employee(4, "Priya", "IT", 60000,
                    Arrays.asList("Python", "Java", "Spring Boot")),

            new Employee(5, "Karan", "Finance", 40000,
                    Arrays.asList("Excel", "SQL", "Power BI")),

            new Employee(6, "Neha", "IT", 55000,
                    Arrays.asList("Java", "Kafka", "AWS")),

            new Employee(7, "Rohit", "IT", 65000,
                         Arrays.asList("Java", "AWS")),
            new Employee(7, "Rohit", "IT", 10000,
                    Arrays.asList("Java", "AWS"))
    );
}
