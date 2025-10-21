// 文件名: Checker.java
import java.io.*;
import java.util.*;

public class Checker {
    public void checkAnswers(String exerciseFile, String answerFile) {
        List<String> exercises = readFile(exerciseFile);
        List<String> userAnswers = readFile(answerFile);
        List<Integer> correct = new ArrayList<>();
        List<Integer> wrong = new ArrayList<>();

        for (int i = 0; i < exercises.size(); i++) {
            String expLine = exercises.get(i).replaceAll("^\\d+\\.\\s*", "").replace(" =", "");
            Fraction expected = Evaluator.evaluate(new Expression(expLine));
            String ansLine = userAnswers.get(i).replaceAll("^\\d+\\.\\s*", "");
            Fraction provided = Fraction.parse(ansLine);
            if (expected != null && expected.equals(provided)) {
                correct.add(i + 1);
            } else {
                wrong.add(i + 1);
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Correct: ").append(correct.size()).append(" (").append(join(correct, ", ")).append(")\n");
        sb.append("Wrong: ").append(wrong.size()).append(" (").append(join(wrong, ", ")).append(")\n");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Grade.txt"))) {
            writer.write(sb.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<String> readFile(String file) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lines;
    }

    private String join(List<Integer> list, String sep) {
        if (list.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) sb.append(sep);
            sb.append(list.get(i));
        }
        return sb.toString();
    }
}