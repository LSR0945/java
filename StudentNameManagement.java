
import java.util.Scanner;

public class StudentNameManagement {
    String student[] = {"satish","varish","vishal","prince","jitendra"};
    void std(int n){
        try {
            System.out.println(student[n]);
            System.out.println("varish chut chatora ka number aa gya re");
        }  
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");

        }
       
    }

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    StudentNameManagement s = new StudentNameManagement();
    System.out.println("Enter the index for element ");
    int n = sc.nextInt();
    s.std(n);
    
    }
}
