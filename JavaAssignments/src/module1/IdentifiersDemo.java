import java.util.Scanner;

public class IdentifiersDemo {

    static boolean isValidIdentifier(String identifier) {

        if (identifier.isEmpty()) {
            return false;
        }

        if (!Character.isJavaIdentifierStart(identifier.charAt(0))) {
            return false;
        }

        for (int i = 1; i < identifier.length(); i++) {

            if (!Character.isJavaIdentifierPart(identifier.charAt(i))) {
                return false;
            }
        }

        String[] keywords = {
            "class", "public", "private", "protected",
            "static", "void", "int", "float", "double",
            "if", "else", "for", "while", "return",
            "new", "this", "final"
        };

        for (String keyword : keywords) {
            if (identifier.equals(keyword)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an identifier: ");
        String identifier = sc.nextLine();

        if (isValidIdentifier(identifier)) {
            System.out.println(identifier
                    + " is a valid identifier.");
        } else {
            System.out.println(identifier
                    + " is an invalid identifier.");
        }

        sc.close();
    }
}