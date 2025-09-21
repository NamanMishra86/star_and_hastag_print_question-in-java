import java.util.Scanner;

public class star {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 != 0) {
            
            for (int i = 1; i <= num; i += 2) {
                System.out.println(" ".repeat(num) + " ".repeat((num - i) / 2) + "*".repeat(i));
            }

            
            for (int i = 1; i < num - 1; i++) {
                System.out.println(" ".repeat(num) + "@" + " ".repeat(num - 2) + "@");
            }

           
            System.out.println("*".repeat(num) + "@" + " ".repeat(num - 2) + "@" + "*".repeat(num));

            
            for (int i = num - 2; i > 0; i -= 2) {
                System.out.println(" ".repeat((num - i) / 2) + "*".repeat(i) + " ".repeat(num) + " ".repeat(num - i) + "*".repeat(i));
            }
        }
    }
}
