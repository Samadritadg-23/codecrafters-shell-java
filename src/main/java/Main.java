import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("$ ");

            String c = sc.nextLine();

            if (c.isEmpty()) {
                continue;
            }

            String[] parts = c.split(" ");
            String command = parts[0];

            if (c.equals("exit")) {
                break;
            }

            else if (command.equals("echo")) {
                if (c.length() > 5)
                    System.out.println(c.substring(5));
                else
                    System.out.println();
            }

            else if (command.equals("type")) {

                String subCommand = c.substring(5);

                if (subCommand.equals("echo") ||
                    subCommand.equals("type") ||
                    subCommand.equals("exit")) {

                    System.out.println(subCommand + " is a shell builtin");
                }

                else {

                    File executable = findExecutable(subCommand);

                    if (executable != null) {
                        System.out.println(subCommand + " is " + executable.getAbsolutePath());
                    } else {
                        System.out.println(subCommand + ": not found");
                    }
                }
            }

            else {

                File executable = findExecutable(command);

                if (executable == null) {
                    System.out.println(command + ": command not found");
                    continue;
                }

                parts[0] = executable.getAbsolutePath();

                ProcessBuilder pb = new ProcessBuilder(parts);

                Process process = pb.start();

                BufferedReader reader =
                        new BufferedReader(
                                new InputStreamReader(process.getInputStream()));

                String line;

                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }

                process.waitFor();
            }
        }

        sc.close();
    }

    private static File findExecutable(String command) {

        String path = System.getenv("PATH");

        String[] directories = path.split(File.pathSeparator);

        for (String dir : directories) {

            File file = new File(dir, command);

            if (file.exists() && file.canExecute()) {
                return file;
            }
        }

        return null;
    }
}