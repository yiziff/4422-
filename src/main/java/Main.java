// 文件名: Main.java
public class Main {
    public static void main(String[] args) {
        if (args.length < 2) {
            printHelp();
            return;
        }

        try {
            if ("-n".equals(args[0])) {
                int n = Integer.parseInt(args[1]);
                if (args.length < 4 || !"-r".equals(args[2])) {
                    System.out.println("Missing -r parameter.");
                    printHelp();
                    return;
                }
                int r = Integer.parseInt(args[3]);
                if (r < 1) {
                    System.out.println("-r must be at least 1.");
                    return;
                }
                new Generator().generateExercises(n, r);
                System.out.println("Generated " + n + " exercises.");
            } else if ("-e".equals(args[0])) {
                String e = args[1];
                if (args.length < 4 || !"-a".equals(args[2])) {
                    System.out.println("Missing -a parameter.");
                    printHelp();
                    return;
                }
                String a = args[3];
                new Checker().checkAnswers(e, a);
                System.out.println("Grading complete. See Grade.txt");
            } else {
                printHelp();
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
            printHelp();
        }
    }

    private static void printHelp() {
        System.out.println("Usage:");
        System.out.println("Generate exercises: java Main -n <number> -r <range>");
        System.out.println("Grade answers: java Main -e <exercisefile.txt> -a <answerfile.txt>");
    }
}