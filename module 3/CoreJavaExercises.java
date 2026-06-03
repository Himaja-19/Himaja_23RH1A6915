import java.util.*;
import java.io.*;
import java.nio.file.*;
import java.net.http.*;
import java.net.URI;
import java.lang.reflect.*;
import java.util.stream.*;
import java.util.concurrent.*;

public class CoreJavaExercises {

    // ============================================================
    // TASK 1: Hello World Program
    // ============================================================
    static void task1() {
        System.out.println("Hello, World!");
    }

    // ============================================================
    // TASK 2: Simple Calculator
    // ============================================================
    static void task2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();
        System.out.print("Choose operation (+, -, *, /): ");
        char op = sc.next().charAt(0);
        switch (op) {
            case '+': System.out.println("Result: " + (a + b)); break;
            case '-': System.out.println("Result: " + (a - b)); break;
            case '*': System.out.println("Result: " + (a * b)); break;
            case '/':
                if (b != 0) System.out.println("Result: " + (a / b));
                else System.out.println("Cannot divide by zero!");
                break;
            default: System.out.println("Invalid operator!");
        }
    }

    // ============================================================
    // TASK 3: Even or Odd Checker
    // ============================================================
    static void task3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        System.out.println(n + " is " + (n % 2 == 0 ? "Even" : "Odd"));
    }

    // ============================================================
    // TASK 4: Leap Year Checker
    // ============================================================
    static void task4() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        System.out.println(year + " is " + (isLeap ? "a Leap Year" : "not a Leap Year"));
    }

    // ============================================================
    // TASK 5: Multiplication Table
    // ============================================================
    static void task5() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

    // ============================================================
    // TASK 6: Data Type Demonstration
    // ============================================================
    static void task6() {
        int myInt = 100;
        float myFloat = 3.14f;
        double myDouble = 9.99;
        char myChar = 'A';
        boolean myBool = true;
        System.out.println("int: " + myInt);
        System.out.println("float: " + myFloat);
        System.out.println("double: " + myDouble);
        System.out.println("char: " + myChar);
        System.out.println("boolean: " + myBool);
    }

    // ============================================================
    // TASK 7: Type Casting Example
    // ============================================================
    static void task7() {
        double d = 9.78;
        int i = (int) d;
        System.out.println("double to int: " + d + " → " + i);
        int x = 5;
        double y = (double) x;
        System.out.println("int to double: " + x + " → " + y);
    }

    // ============================================================
    // TASK 8: Operator Precedence
    // ============================================================
    static void task8() {
        int result1 = 10 + 5 * 2;
        int result2 = (10 + 5) * 2;
        int result3 = 10 + 6 / 2 - 1;
        System.out.println("10 + 5 * 2 = " + result1 + " (multiplication first)");
        System.out.println("(10 + 5) * 2 = " + result2 + " (brackets first)");
        System.out.println("10 + 6 / 2 - 1 = " + result3 + " (division first)");
    }

    // ============================================================
    // TASK 9: Grade Calculator
    // ============================================================
    static void task9() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();
        String grade;
        if (marks >= 90) grade = "A";
        else if (marks >= 80) grade = "B";
        else if (marks >= 70) grade = "C";
        else if (marks >= 60) grade = "D";
        else grade = "F";
        System.out.println("Grade: " + grade);
    }

    // ============================================================
    // TASK 10: Number Guessing Game
    // ============================================================
    static void task10() {
        Scanner sc = new Scanner(System.in);
        int secret = new Random().nextInt(100) + 1;
        int guess = 0;
        System.out.println("Guess the number between 1 and 100:");
        while (guess != secret) {
            System.out.print("Your guess: ");
            guess = sc.nextInt();
            if (guess < secret) System.out.println("Too low!");
            else if (guess > secret) System.out.println("Too high!");
            else System.out.println("Correct! The number was " + secret);
        }
    }

    // ============================================================
    // TASK 11: Factorial Calculator
    // ============================================================
    static void task11() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();
        long factorial = 1;
        for (int i = 1; i <= n; i++) factorial *= i;
        System.out.println("Factorial of " + n + " = " + factorial);
    }

    // ============================================================
    // TASK 12: Method Overloading
    // ============================================================
    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }
    static int add(int a, int b, int c) { return a + b + c; }

    static void task12() {
        System.out.println("add(2, 3) = " + add(2, 3));
        System.out.println("add(2.5, 3.5) = " + add(2.5, 3.5));
        System.out.println("add(1, 2, 3) = " + add(1, 2, 3));
    }

    // ============================================================
    // TASK 13: Recursive Fibonacci
    // ============================================================
    static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    static void task13() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Fibonacci(" + n + ") = " + fibonacci(n));
    }

    // ============================================================
    // TASK 14: Array Sum and Average
    // ============================================================
    static void task14() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + (double) sum / n);
    }

    // ============================================================
    // TASK 15: String Reversal
    // ============================================================
    static void task15() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("Reversed: " + reversed);
    }

    // ============================================================
    // TASK 16: Palindrome Checker
    // ============================================================
    static void task16() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine().replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println(str.equals(reversed) ? "It is a Palindrome!" : "Not a Palindrome.");
    }

    // ============================================================
    // TASK 17: Class and Object Creation
    // ============================================================
    static class Car {
        String make, model;
        int year;
        Car(String make, String model, int year) {
            this.make = make; this.model = model; this.year = year;
        }
        void displayDetails() {
            System.out.println("Car: " + year + " " + make + " " + model);
        }
    }

    static void task17() {
        Car c1 = new Car("Toyota", "Camry", 2022);
        Car c2 = new Car("Honda", "Civic", 2021);
        c1.displayDetails();
        c2.displayDetails();
    }

    // ============================================================
    // TASK 18: Inheritance Example
    // ============================================================
    static class Animal {
        void makeSound() { System.out.println("Some generic animal sound"); }
    }
    static class Dog extends Animal {
        @Override
        void makeSound() { System.out.println("Bark"); }
    }

    static void task18() {
        Animal a = new Animal();
        Dog d = new Dog();
        a.makeSound();
        d.makeSound();
    }

    // ============================================================
    // TASK 19: Interface Implementation
    // ============================================================
    interface Playable { void play(); }

    static class Guitar implements Playable {
        public void play() { System.out.println("Playing Guitar!"); }
    }
    static class Piano implements Playable {
        public void play() { System.out.println("Playing Piano!"); }
    }

    static void task19() {
        Playable g = new Guitar();
        Playable p = new Piano();
        g.play();
        p.play();
    }

    // ============================================================
    // TASK 20: Try-Catch Example
    // ============================================================
    static void task20() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first integer: ");
        int a = sc.nextInt();
        System.out.print("Enter second integer: ");
        int b = sc.nextInt();
        try {
            System.out.println("Result: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        }
    }

    // ============================================================
    // TASK 21: Custom Exception
    // ============================================================
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String msg) { super(msg); }
    }

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age " + age + " is invalid! Must be 18 or above.");
    }

    static void task21() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        try {
            checkAge(age);
            System.out.println("Age is valid. Welcome!");
        } catch (InvalidAgeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }

    // ============================================================
    // TASK 22: File Writing
    // ============================================================
    static void task22() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text to write to file: ");
        String text = sc.nextLine();
        try (FileWriter fw = new FileWriter("output.txt")) {
            fw.write(text);
            System.out.println("Data written to output.txt successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // ============================================================
    // TASK 23: File Reading
    // ============================================================
    static void task23() {
        try (BufferedReader br = new BufferedReader(new FileReader("output.txt"))) {
            String line;
            System.out.println("Contents of output.txt:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // ============================================================
    // TASK 24: ArrayList Example
    // ============================================================
    static void task24() {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        System.out.print("How many names to add? ");
        int n = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names.add(sc.nextLine());
        }
        System.out.println("All names: " + names);
    }

    // ============================================================
    // TASK 25: HashMap Example
    // ============================================================
    static void task25() {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> map = new HashMap<>();
        System.out.print("How many entries to add? ");
        int n = sc.nextInt(); sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter student ID: ");
            int id = sc.nextInt(); sc.nextLine();
            System.out.print("Enter student name: ");
            String name = sc.nextLine();
            map.put(id, name);
        }
        System.out.print("Enter ID to search: ");
        int searchId = sc.nextInt();
        System.out.println("Name: " + map.getOrDefault(searchId, "Not found"));
    }

    // ============================================================
    // TASK 26: Thread Creation
    // ============================================================
    static class MyThread extends Thread {
        String msg;
        MyThread(String msg) { this.msg = msg; }
        public void run() {
            for (int i = 0; i < 3; i++)
                System.out.println(msg + " - count: " + (i + 1));
        }
    }

    static void task26() throws InterruptedException {
        MyThread t1 = new MyThread("Thread 1");
        MyThread t2 = new MyThread("Thread 2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    // ============================================================
    // TASK 27: Lambda Expressions
    // ============================================================
    static void task27() {
        List<String> names = new ArrayList<>(Arrays.asList("Banana", "Apple", "Mango", "Cherry"));
        Collections.sort(names, (a, b) -> a.compareTo(b));
        System.out.println("Sorted list: " + names);
    }

    // ============================================================
    // TASK 28: Stream API
    // ============================================================
    static void task28() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + evens);
    }

    // ============================================================
    // TASK 29: Records (Java 16+)
    // ============================================================
    record Person(String name, int age) {}

    static void task29() {
        List<Person> people = List.of(
            new Person("Alice", 25),
            new Person("Bob", 17),
            new Person("Charlie", 30)
        );
        System.out.println("Adults:");
        people.stream()
              .filter(p -> p.age() >= 18)
              .forEach(System.out::println);
    }

    // ============================================================
    // TASK 30: Pattern Matching for switch (Java 21)
    // ============================================================
    static void checkType(Object obj) {
        String result = switch (obj) {
            case Integer i -> "Integer: " + i;
            case String s  -> "String: " + s;
            case Double d  -> "Double: " + d;
            default        -> "Unknown type";
        };
        System.out.println(result);
    }

    static void task30() {
        checkType(42);
        checkType("Hello");
        checkType(3.14);
        checkType(true);
    }

    // ============================================================
    // TASK 31: Basic JDBC Connection (template - needs MySQL setup)
    // ============================================================
    static void task31() {
        System.out.println("JDBC Task - Requires MySQL setup.");
        System.out.println("Code template:");
        System.out.println("  Connection con = DriverManager.getConnection(url, user, pass);");
        System.out.println("  Statement st = con.createStatement();");
        System.out.println("  ResultSet rs = st.executeQuery(\"SELECT * FROM students\");");
        System.out.println("  while(rs.next()) System.out.println(rs.getString(\"name\"));");
    }

    // ============================================================
    // TASK 32: Insert and Update in JDBC (template)
    // ============================================================
    static void task32() {
        System.out.println("JDBC Insert/Update Task - Requires MySQL setup.");
        System.out.println("Use PreparedStatement:");
        System.out.println("  PreparedStatement ps = con.prepareStatement(\"INSERT INTO students VALUES(?,?)\");");
        System.out.println("  ps.setInt(1, 1); ps.setString(2, \"Alice\"); ps.executeUpdate();");
    }

    // ============================================================
    // TASK 33: Transaction Handling in JDBC (template)
    // ============================================================
    static void task33() {
        System.out.println("JDBC Transaction Task - Requires MySQL setup.");
        System.out.println("Template:");
        System.out.println("  con.setAutoCommit(false);");
        System.out.println("  // debit and credit operations");
        System.out.println("  con.commit(); // or con.rollback();");
    }

    // ============================================================
    // TASK 34: Java Modules (template - needs separate module folders)
    // ============================================================
    static void task34() {
        System.out.println("Java Modules Task - Requires separate module folder setup.");
        System.out.println("Create module-info.java with: module com.greetings { requires com.utils; }");
        System.out.println("Compile: javac --module-source-path src -d out -m com.greetings");
    }

    // ============================================================
    // TASK 35: TCP Client-Server Chat (template)
    // ============================================================
    static void task35() {
        System.out.println("TCP Chat Task - Run server and client in separate terminals.");
        System.out.println("Server: ServerSocket ss = new ServerSocket(8080);");
        System.out.println("Client: Socket s = new Socket(\"localhost\", 8080);");
    }

    // ============================================================
    // TASK 36: HTTP Client API (Java 11+)
    // ============================================================
    static void task36() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.github.com"))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Status: " + response.statusCode());
        System.out.println("Body (first 200 chars): " + response.body().substring(0, 200));
    }

    // ============================================================
    // TASK 37: Using javap to Inspect Bytecode
    // ============================================================
    static void task37() {
        System.out.println("Javap Task - Run in terminal:");
        System.out.println("  javac CoreJavaExercises.java");
        System.out.println("  javap -c CoreJavaExercises");
    }

    // ============================================================
    // TASK 38: Decompile a Class File
    // ============================================================
    static void task38() {
        System.out.println("Decompile Task - Use JD-GUI or CFR tool:");
        System.out.println("  Download CFR: java -jar cfr.jar CoreJavaExercises.class");
        System.out.println("  Or open .class file in JD-GUI application");
    }

    // ============================================================
    // TASK 39: Reflection in Java
    // ============================================================
    static void task39() throws Exception {
        Class<?> cls = Class.forName("CoreJavaExercises");
        Method[] methods = cls.getDeclaredMethods();
        System.out.println("Methods in CoreJavaExercises:");
        for (Method m : methods) {
            System.out.println("  " + m.getName() + " | params: " + m.getParameterCount());
        }
    }

    // ============================================================
    // TASK 40: Virtual Threads (Java 21)
    // ============================================================
    static void task40() throws InterruptedException {
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            int id = i;
            Thread t = Thread.ofVirtual().start(() ->
                System.out.println("Virtual Thread " + id + " running")
            );
            threads.add(t);
        }
        for (Thread t : threads) t.join();
        System.out.println("All virtual threads done!");
    }

    // ============================================================
    // TASK 41: Executor Service and Callable
    // ============================================================
    static void task41() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Callable<Integer>> tasks = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            int num = i;
            tasks.add(() -> {
                System.out.println("Task " + num + " running in " + Thread.currentThread().getName());
                return num * num;
            });
        }
        List<Future<Integer>> results = executor.invokeAll(tasks);
        for (Future<Integer> f : results) {
            System.out.println("Result: " + f.get());
        }
        executor.shutdown();
    }

    // ============================================================
    // MAIN METHOD - Run all tasks
    // ============================================================
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== Core Java Exercises =====");
        System.out.println("Which task to run? (1-41): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1  -> task1();
            case 2  -> task2();
            case 3  -> task3();
            case 4  -> task4();
            case 5  -> task5();
            case 6  -> task6();
            case 7  -> task7();
            case 8  -> task8();
            case 9  -> task9();
            case 10 -> task10();
            case 11 -> task11();
            case 12 -> task12();
            case 13 -> task13();
            case 14 -> task14();
            case 15 -> task15();
            case 16 -> task16();
            case 17 -> task17();
            case 18 -> task18();
            case 19 -> task19();
            case 20 -> task20();
            case 21 -> task21();
            case 22 -> task22();
            case 23 -> task23();
            case 24 -> task24();
            case 25 -> task25();
            case 26 -> task26();
            case 27 -> task27();
            case 28 -> task28();
            case 29 -> task29();
            case 30 -> task30();
            case 31 -> task31();
            case 32 -> task32();
            case 33 -> task33();
            case 34 -> task34();
            case 35 -> task35();
            case 36 -> task36();
            case 37 -> task37();
            case 38 -> task38();
            case 39 -> task39();
            case 40 -> task40();
            case 41 -> task41();
            default -> System.out.println("Invalid choice!");
        }
    }
}