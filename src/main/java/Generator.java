// 文件名: Generator.java
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Generator {
    private Set<String> unique = new HashSet<>();
    private int range;
    private Random rand = new Random();

    public void generateExercises(int n, int r) {
        range = r;
        List<String> exercises = new ArrayList<>();
        List<String> answers = new ArrayList<>();

        int attempts = 0;
        while (exercises.size() < n && attempts < n * 10) { // 防止无限循环
            attempts++;
            Expression exp = Expression.generateRandom(3, range, rand);
            String expStr = exp.toString();
            String norm = normalize(expStr);
            if (unique.contains(norm)) continue;
            Fraction result = Evaluator.evaluate(exp);
            if (result == null) continue;
            unique.add(norm);
            exercises.add((exercises.size() + 1) + ". " + expStr + " =");
            answers.add((answers.size() + 1) + ". " + result.toString());
        }

        writeFile("Exercises.txt", exercises);
        writeFile("Answers.txt", answers);
    }

    private String normalize(String exp) {
        // 实现简单规范：移除空格，排序 + 和 × 的操作数
        // 为完整，需要解析树并排序可交换部分
        // 这里简单实现为排序字符串，但不完美
        exp = exp.replaceAll("\\s+", "");
        // TODO: 更复杂的规范，如转换为RPN并排序
        return exp;
    }

    private void writeFile(String file, List<String> lines) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}