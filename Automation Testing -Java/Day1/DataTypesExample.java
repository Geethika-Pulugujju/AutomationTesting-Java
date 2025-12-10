public class DataTypesExample {

    public static void main(String[] args) {

        // Integer data types
        byte age = 25;           // 1 byte
        short year = 2025;       // 2 bytes
        int salary = 50000;      // 4 bytes
        long population = 8000000000L;  // 8 bytes

        // Floating point data types
        float marks = 85.5f;     // 4 bytes (must use 'f')
        double price = 999.99;   // 8 bytes, more precise

        // Character data type
        char grade = 'A';        // single character

        // Boolean data type
        boolean isJavaFun = true;

        // String (not a primitive type, but widely used)
        String name = "Amrutha";

        // Printing all values
        System.out.println("Age: " + age);
        System.out.println("Year: " + year);
        System.out.println("Salary: " + salary);
        System.out.println("Population: " + population);
        System.out.println("Marks: " + marks);
        System.out.println("Price: " + price);
        System.out.println("Grade: " + grade);
        System.out.println("Is Java Fun? " + isJavaFun);
        System.out.println("Name: " + name);
    }
}