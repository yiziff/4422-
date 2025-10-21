// 文件名: Evaluator.java
public class Evaluator {
    private static int pos;

    public static Fraction evaluate(Expression exp) {
        try {
            pos = 0;
            String expr = exp.toString().replaceAll("\\s+", ""); // 去除空格
            Fraction result = parseExpression(expr);
            if (pos != expr.length()) throw new IllegalArgumentException("Invalid expression");
            return result;
        } catch (Exception e) {
            return null;
        }
    }

    private static Fraction parseExpression(String s) {
        Fraction result = parseTerm(s);
        while (pos < s.length() && (s.charAt(pos) == '+' || s.charAt(pos) == '-')) {
            char op = s.charAt(pos++);
            Fraction term = parseTerm(s);
            if (op == '+') {
                result = result.add(term);
            } else {
                Fraction newResult = result.subtract(term);
                if (!result.greaterOrEqual(term)) return null; // 负数
                result = newResult;
            }
        }
        return result;
    }

    private static Fraction parseTerm(String s) {
        Fraction result = parseFactor(s);
        while (pos < s.length() && (s.charAt(pos) == '×' || s.charAt(pos) == '÷')) {
            char op = s.charAt(pos++);
            Fraction factor = parseFactor(s);
            if (op == '×') {
                result = result.multiply(factor);
            } else {
                if (factor.equals(new Fraction(0))) return null;
                result = result.divide(factor);
                // 检查除法结果是否为真分数
                if (!result.isProperFraction()) return null; // 改为调用 isProperFraction
            }
        }
        return result;
    }

    private static Fraction parseFactor(String s) {
        if (pos >= s.length()) throw new IllegalArgumentException("Unexpected end");
        if (s.charAt(pos) == '(') {
            pos++;
            Fraction result = parseExpression(s);
            if (pos >= s.length() || s.charAt(pos) != ')') throw new IllegalArgumentException("Mismatched parentheses");
            pos++;
            return result;
        } else {
            return parseNumber(s);
        }
    }

    private static Fraction parseNumber(String s) {
        int start = pos;
        while (pos < s.length() && (Character.isDigit(s.charAt(pos)) || s.charAt(pos) == '/' || s.charAt(pos) == '\'')) {
            pos++;
        }
        String numStr = s.substring(start, pos);
        return Fraction.parse(numStr);
    }
}