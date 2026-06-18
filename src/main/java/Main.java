import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc= new Scanner (System.in);
        while (true) { 
            System.out.print("$ ");
            String c=sc.nextLine();
            if (c.equals("exit")){
                break;
            }
            System.out.println(c+": command not found");
            
        }
        
    }
}
