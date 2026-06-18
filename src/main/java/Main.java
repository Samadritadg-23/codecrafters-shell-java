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
            else if((c.split(" "))[0].equals("echo")){
                System.out.println(c.substring(5));
            }
            else{
                System.out.println(c+": command not found");
            }
            
            
        }
        
    }
}
