import java.util.Scanner;

class strings {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        System.out.print("Enter character/sequence to search: ");
        String search = sc.nextLine();

        System.out.print("Enter second email address: ");
        String email2 = sc.nextLine();

        // 1. Length
        System.out.println("Length: " + email.length());

        // 2. Username
        int pos = email.indexOf("@");
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        // 3. Domain
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Valid BMSCE Email");
        else
            System.out.println("Not a BMSCE Email");

        // 4. Convert to lowercase
        System.out.println("Lowercase: " + email.toLowerCase());

        // 5. Starts with prefix
        if (email.startsWith(prefix))
            System.out.println("Email starts with prefix");
        else
            System.out.println("Email does not start with prefix");

        // 6. Ends with valid domain
        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Email ends with valid domain");
        else
            System.out.println("Email does not end with valid domain");

        // 7. Replace domain
        System.out.println("Updated Email: " +
                email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        // 8. Contains a sequence
        if (email.contains(search))
            System.out.println("Email contains " + search);
        else
            System.out.println("Email does not contain " + search);

        // 9. Remove leading and trailing spaces
        System.out.println("Trimmed Email: " + email.trim());

        // 10. Compare two emails ignoring case
        if (email.equalsIgnoreCase(email2))
            System.out.println("Both emails are identical");
        else
            System.out.println("Emails are different");

        sc.close();
    }
}