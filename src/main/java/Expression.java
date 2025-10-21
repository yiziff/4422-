// 文件名: Expression.java
import java.util.Random;

public class Expression {
    private String expr;

    public Expression(String expr) {
        this.expr = expr;
    }

    @Override
    public String toString() {
        return expr;
    }

    public static Expression generateRandom(int maxOps, int range, Random rand) {
        int ops = rand.nextInt(maxOps) + 1; // 至少1个运算符，但需求是不超过3
        return new Expression(generateExpr(ops, range, rand));
    }

    private static String generateExpr(int opsLeft, int range, Random rand) {
        if (opsLeft == 0) {
            return generateNumber(range, rand);
        }
        int leftOps = rand.nextInt(opsLeft);
        String left = generateExpr(leftOps, range, rand);
        String right = generateExpr(opsLeft - 1 - leftOps, range, rand);
        char op = randomOp(rand);
        String expr = left + " " + op + " " + right;
        if (rand.nextBoolean() && opsLeft > 1) { // 随机加括号
            expr = "(" + expr + ")";
        }
        // 验证
        Fraction val = Evaluator.evaluate(new Expression(expr));
        if (val == null) {
            return generateExpr(opsLeft, range, rand); // 重试
        }
        return expr;
    }

    private static String generateNumber(int range, Random rand) {
        if (rand.nextBoolean()) {
            // 自然数 0到range-1
            return String.valueOf(rand.nextInt(range));
        } else {
            // 真分数 num/den, num < den, den <= range
            long num = rand.nextInt(range - 1) + 1;
            long den = rand.nextInt(range - 1) + num + 1;
            return num + "/" + den;
        }
    }

    private static char randomOp(Random rand) {
        char[] ops = {'+', '-', '×', '÷'};
        return ops[rand.nextInt(ops.length)];
    }
}