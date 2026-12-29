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

    List<String> cities = Arrays.asList(
            "Delhi",
            "Mumbai",
            "Bangalore",
            "Hyderabad",
            "Chennai",
            "Pune",
            "Kolkata",
            "Jaipur",
            "Lucknow",
            "Ghaziabad",
            "Delhi",
            "Mumbai",
            "Pune",
            "Noida",
            "Gurgaon",
            "Chandigarh",
            "Agra",
            "Varanasi",
            "Patna",
            "Bhopal",
            "Jaipur",
            "Delhi",
            "Noida",
            "Mumbai",
            "Indore",
            "Surat",
            "Ahmedabad",
            "Nagpur",
            "Kanpur",
            "Lucknow",
            "Gurgaon",
            "Pune",
            "Chandigarh",
            "Delhi",
            "Mumbai",
            "Bangalore",
            "Hyderabad",
            "Agra",
            "Noida",
            "Jaipur",
            "Modinagar"
    );

    List<Employee> employees = Arrays.asList(

            new Employee(1, "Aman", "IT", 45000,
                    Arrays.asList("Java", "Spring Boot", "MySQL"), 24),

            new Employee(2, "Rahul", "IT", 50000,
                    Arrays.asList("Java", "Docker", "Kafka", "Spring Boot"), 26),

            new Employee(3, "Suhani", "HR", 35000,
                    Arrays.asList("Excel", "Communication", "Recruitment"), 25),

            new Employee(4, "Priya", "IT", 60000,
                    Arrays.asList("Python", "Java", "Spring Boot"), 28),

            new Employee(5, "Karan", "Finance", 40000,
                    Arrays.asList("Excel", "SQL", "Power BI"), 27),

            new Employee(6, "Neha", "IT", 55000,
                    Arrays.asList("Java", "Kafka", "AWS"), 29),

            new Employee(7, "Rohit", "IT", 65000,
                    Arrays.asList("Java", "AWS", "Docker"), 30),

            new Employee(8, "Ankit", "Marketing", 38000,
                    Arrays.asList("SEO", "Google Analytics", "Content Writing"), 24),

            new Employee(9, "Sneha", "HR", 42000,
                    Arrays.asList("Recruitment", "Communication", "Excel"), 26),

            new Employee(10, "Vishal", "Finance", 75000,
                    Arrays.asList("SQL", "Python", "Power BI"), 32),

            new Employee(11, "Aman", "IT", 70000,
                    Arrays.asList("Java", "Microservices", "AWS", "Kafka"), 27),

            new Employee(12, "Rahul", "Sales", 48000,
                    Arrays.asList("Communication", "CRM", "Negotiation"), 25),

            new Employee(13, "Priya", "Marketing", 52000,
                    Arrays.asList("SEO", "Content Writing", "Google Ads"), 29),

            new Employee(14, "Karan", "IT", 85000,
                    Arrays.asList("Java", "Spring Boot", "Docker", "Kubernetes"), 34),

            new Employee(15, "Neha", "Finance", 62000,
                    Arrays.asList("Excel", "SQL", "Accounting"), 31),

            new Employee(16, "Rohit", "Sales", 30000,
                    Arrays.asList("CRM", "Communication"), 23),

            new Employee(17, "Sneha", "IT", 95000,
                    Arrays.asList("Java", "Python", "AWS", "Kafka"), 35),

            new Employee(18, "Ankit", "HR", 45000,
                    Arrays.asList("Recruitment", "Communication"), 28),

            new Employee(19, "Vishal", "Marketing", 58000,
                    Arrays.asList("SEO", "Google Analytics", "Google Ads"), 30),

            new Employee(20, "Suhani", "Finance", 110000,
                    Arrays.asList("SQL", "Python", "Power BI", "Excel"), 36)
    );}
