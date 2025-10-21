import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MathExerciseTest {

    private Generator generator;
    private Evaluator evaluator;

    @BeforeEach
    void setUp() {
        generator = new Generator();
        evaluator = new Evaluator(); // 如果需要单独测试 Evaluator
    }

    @Test
    void testGenerateExercises() {
        // 测试生成 5 道题目，范围 5
        generator.generateExercises(5, 5);
        // 读取文件验证
        java.util.List<String> exercises = readFile("Exercises.txt");
        java.util.List<String> answers = readFile("Answers.txt");
        assertEquals(5, exercises.size(), "Should generate 5 exercises");
        assertEquals(5, answers.size(), "Should generate 5 answers");
        // 验证格式和约束（简单检查）
        for (String exercise : exercises) {
            assertTrue(exercise.contains("="), "Exercise should contain =");

        }
    }

    @Test
    void testEvaluatorWithFraction() {
        // 测试真分数运算 1/2 + 1/3
        Expression exp = new Expression("1/2 + 1/3");
        Fraction result = Evaluator.evaluate(exp);
        assertNotNull(result, "Evaluation should not fail");
        Fraction expected = Fraction.parse("5/6"); // 1/2 + 1/3 = 5/6
        assertEquals(expected, result, "1/2 + 1/3 should be 5/6");
    }

    @Test
    void testNoNegativeResult() {
        // 测试减法不产生负数
        Expression exp = new Expression("1 - 1/2"); // 应重试或验证
        Fraction result = Evaluator.evaluate(exp);
        assertNotNull(result, "Should handle or reject negative");
        assertTrue(result.greaterOrEqual(new Fraction(0)), "Result should not be negative");
    }

    // 辅助方法：读取文件
    private java.util.List<String> readFile(String fileName) {
        java.util.List<String> lines = new java.util.ArrayList<>();
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        return lines;
    }
}