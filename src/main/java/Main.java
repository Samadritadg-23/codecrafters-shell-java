import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc= new Scanner (System.in);
        while (true) { 
            System.out.print("$ ");
            String c=sc.nextLine();
            String command=(c.split(" "))[0];
            if (c.equals("exit")){
                break;
            }
            else if(command.equals("echo")){
                System.out.println(c.substring(5));
            }
            else if(command.equals("type")){
                String sub_command=c.substring(5);
                if(sub_command.equals("echo") || sub_command.equals("type") || sub_command.equals("exit")){
                    System.out.println(sub_command+ " is a shell builtin");
                }
                else{
                    System.out.println(sub_command+": not found");
                }


            }
            else{
                System.out.println(c+": command not found");
            }
            
            
        }
        
    }
}
