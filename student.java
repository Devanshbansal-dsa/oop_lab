import java.util.Scanner;

class student { 
    int usn; 
    String name; 

    void accept() { 
        Scanner sc = new Scanner(System.in); 
        System.out.println("enter usn"); 
        usn = sc.nextInt(); 
        sc.nextLine(); 
        System.out.println("enter name"); 
        name = sc.nextLine(); 
    } 

    void display() { 
        System.out.println("usn" + usn); 
        System.out.println("name" + name); 
    } 
} 

class demo { 
    public static void main(String args[]) { 
        Scanner sc = new Scanner(System.in); 
        int n = sc.nextInt(); 
        
        student[] s = new student[n]; 
        
        for (int i = 0; i < n; i++) { 
            s[i] = new student(); 
            s[i].accept(); 
        } 
        
        for (int i = 0; i < n; i++) { 
            s[i].display(); 
        } 
    } 
}
