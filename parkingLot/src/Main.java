import commands.CommandProcessor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);
                CommandProcessor processor = new CommandProcessor();

                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine().trim();
                    if (line.equals("exit")) break;

                    String result = processor.process(line);
                    if (result != null) {
                        System.out.println(result);
                    }
                }

                scanner.close();
            }
        }
