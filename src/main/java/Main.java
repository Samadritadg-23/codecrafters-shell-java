
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        String currentDirectory = new File(".").getCanonicalPath();

        while (true) {

            System.out.print("$ ");

            if (!sc.hasNextLine()) {
                break;
            }

            String c = sc.nextLine();

            if (c.trim().isEmpty()) {
                continue;
            }

            String[] parts = parseCommand(c);
            String command = parts[0];

            if (command.equals("exit")) {
                break;
            } else if (command.equals("echo")) {

                for (int i = 1; i < parts.length; i++) {
                    if (i > 1) {
                        System.out.print(" ");
                    }
                    System.out.print(parts[i]);
                }
                System.out.println();
            } else if (command.equals("type")) {

                if (parts.length < 2) {
                    continue;
                }

                String subCommand = parts[1];

                if (subCommand.equals("echo")
                        || subCommand.equals("type")
                        || subCommand.equals("exit")
                        || subCommand.equals("pwd")) {

                    System.out.println(subCommand + " is a shell builtin");
                } else {

                    File executable = findExecutable(subCommand);

                    if (executable != null) {
                        System.out.println(
                                subCommand + " is " + executable.getAbsolutePath());
                    } else {
                        System.out.println(subCommand + ": not found");
                    }
                }
            } else if (command.equals("pwd")) {
                System.out.println(currentDirectory);
            } else if (command.equals("cd")) {

                String newpath = parts[1];
                File newdir;

                if ("~".equals(newpath)) {
                    String home = System.getenv("HOME");
                    newdir = new File(home);
                } else if (new File(newpath).isAbsolute()) {
                    newdir = new File(newpath);
                } else {
                    newdir = new File(currentDirectory, newpath);
                }

                newdir = newdir.getCanonicalFile();

                if (newdir.exists() && newdir.isDirectory()) {
                    currentDirectory = newdir.getCanonicalPath();
                } else {
                    System.out.println("cd: " + newpath + ": No such file or directory");
                }
            } else {

                File executable = findExecutable(command);

                if (executable == null) {
                    System.out.println(command + ": command not found");
                    continue;
                }

                ProcessBuilder pb = new ProcessBuilder(parts);
                pb.environment().put(
                        "PATH",
                        executable.getParent()
                        + File.pathSeparator
                        + System.getenv("PATH"));

                pb.inheritIO();

                Process process = pb.start();
                process.waitFor();
            }
        }

        sc.close();
    }

    private static String[] parseCommand(String input) {

    ArrayList<String> parts = new ArrayList<>();
    StringBuilder current = new StringBuilder();

    boolean insideSingleQuotes = false;
    boolean insideDoubleQuotes = false;

    for (int i = 0; i < input.length(); i++) {

        char ch = input.charAt(i);

        // Backslash handling
        if (ch == '\\') {

            // Outside quotes: escape every next character
            if (!insideSingleQuotes && !insideDoubleQuotes) {
                if (i + 1 < input.length()) {
                    current.append(input.charAt(i + 1));
                    i++;
                }
                continue;
            }

            // Inside double quotes
            if (insideDoubleQuotes) {

                if (i + 1 < input.length()) {

                    char next = input.charAt(i + 1);

                    // Only \" and \\ are special in this stage
                    if (next == '"' || next == '\\') {
                        current.append(next);
                        i++;
                    } else {
                        // Keep the backslash literally
                        current.append('\\');
                    }
                } else {
                    current.append('\\');
                }

                continue;
            }

            // Inside single quotes: backslash is literal
            current.append('\\');
            continue;
        }

        // Single quotes toggle (unless inside double quotes)
        if (ch == '\'' && !insideDoubleQuotes) {
            insideSingleQuotes = !insideSingleQuotes;
            continue;
        }

        // Double quotes toggle (unless inside single quotes)
        if (ch == '"' && !insideSingleQuotes) {
            insideDoubleQuotes = !insideDoubleQuotes;
            continue;
        }

        // Whitespace
        if (Character.isWhitespace(ch)) {

            if (insideSingleQuotes || insideDoubleQuotes) {
                current.append(ch);
            } else {
                if (current.length() > 0) {
                    parts.add(current.toString());
                    current.setLength(0);
                }
            }

            continue;
        }

        current.append(ch);
    }

    if (current.length() > 0) {
        parts.add(current.toString());
    }

    return parts.toArray(new String[0]);
}

    private static File findExecutable(String command) {

        String path = System.getenv("PATH");

        if (path == null) {
            return null;
        }

        String[] directories = path.split(File.pathSeparator);

        for (String dir : directories) {

            File file = new File(dir, command);

            if (file.exists() && file.isFile() && file.canExecute()) {
                return file;
            }
        }

        return null;
    }
}
