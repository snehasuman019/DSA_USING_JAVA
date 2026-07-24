import java.util.Scanner;
public class PassOrFail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input marks for 3 subjects
        System.out.print("Enter marks for Subject 1: ");
        int s1 = sc.nextInt();
        System.out.print("Enter marks for Subject 2: ");
        int s2 = sc.nextInt();
        System.out.print("Enter marks for Subject 3: ");
        int s3 = sc.nextInt();

        int total = s1 + s2 + s3;
        double percentage = total / 3.0;

        if (percentage >= 40 && s1 >= 33 && s2 >= 33 && s3 >= 33) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}
