import java.util.Scanner;
public class TaskSix{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String pass = "2026";
        String user = "";
        while(!user.equals(pass)){
            System.out.println("Enter password: ");
            user = input.nextLine();
            if(!user.equals(pass)){
                System.out.println("Wrong password");
                
            }
        }
        System.out.println("Correct");
     }
}
