import java.util.Scanner;


enum Result {
PASS,
FAIL,
ABSENT
}

class Student {
private String usn;
private String name;
private Integer marks; // Wrapper class used instead of primitive int
private Result resultStatus;


public Student(String usn, String name, int rawMarks) {
this.usn = usn;
this.name = name;


this.marks = rawMarks;

this.resultStatus = evaluateResult();
}


private Result evaluateResult() {


if (this.marks == -1) {
return Result.ABSENT;
} else if (this.marks >= 40) {
return Result.PASS;
} else {
return Result.FAIL;
}
}


public void displayResult() {
System.out.println("\n--- Examination Result ---");
System.out.println("USN : " + usn);
System.out.println("Name : " + name);

// UNBOXING: 'this.marks' is unboxed to check if the student was absent
if (this.marks == -1) {
System.out.println("Marks : N/A (Absent)");
} else {
System.out.println("Marks : " + marks);
}

System.out.println("Result Status : " + resultStatus);
}
}

// 3. Main Class
public class ExamResultSystem {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

System.out.print("Enter Student USN: ");
String usn = scanner.nextLine();

System.out.print("Enter Student Name: ");
String name = scanner.nextLine();

System.out.print("Enter Marks (0-100, or -1 if Absent): ");
int inputMarks = scanner.nextInt();

// Create Student object (triggers autoboxing inside the constructor)
Student student = new Student(usn, name, inputMarks);

// Display final result
student.displayResult();

scanner.close();
}
}