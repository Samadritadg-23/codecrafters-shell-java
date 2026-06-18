import java.io.File;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("$ ");

            String c = sc.nextLine();
            String command = c.split(" ")[0];

            if (c.equals("exit")) {
                break;
            }

            else if (command.equals("echo")) {
                System.out.println(c.substring(5));
            }

            else if (command.equals("type")) {

                String sub_command = c.substring(5);

                if (sub_command.equals("echo") ||
                    sub_command.equals("type") ||
                    sub_command.equals("exit")) {

                    System.out.println(sub_command + " is a shell builtin");
                }

                else {

                    String path = System.getenv("PATH");

                    String[] directories = path.split(File.pathSeparator);

                    boolean found = false;

                    for (String dir : directories) {

                        File file = new File(dir, sub_command);

                        if (file.exists() && file.canExecute()) {

                            System.out.println(sub_command + " is " + file.getAbsolutePath());

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println(sub_command + ": not found");
                    }
                }
            }

            else {
                System.out.println(c + ": command not found");
            }

        }
    }
}