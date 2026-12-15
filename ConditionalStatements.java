
public class ConditionalStatements {
    public static void main(String[] args) {

        int marks = 85;

        // 1. If Statement
        if (marks >= 0) {
            System.out.println("Valid Marks");
        }

        // 2. If-Else Statement
        if (marks >= 40) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }

        // 3. If-Else-If Ladder
        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 80) {
            System.out.println("Grade: A");
        } else if (marks >= 70) {
            System.out.println("Grade: B");
        } else if (marks >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }

        // 4. Nested If
        if (marks >= 40) {
            if (marks >= 75) {
                System.out.println("First Division");
            } else {
                System.out.println("Second Division");
            }
        }

        // 5. Switch Statement
        int day = 2;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid Day");
        }
    }
}
