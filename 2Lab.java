public class lab2 {
    public static void main(String[] args) {
        double x = 1.0;
        double a = 2.0;
        double b = 0.5;
        System.out.println("Значения при x = " + x + ", a = " + a + ", b = " + b + "\n");
        double y2 = calculateProblem2(x, a, b);
        printResult(2, x, y2,y = {(a + 1) / 2 * e^x, x > 0; cos(bx + 1), x <= 0});
        double y4 = calculateProblem4(x, a, b);
        printResult(4, x, y4,y = {(a + x^2) / (b + ln|x| + 1), x <= 2; e^x + ln|x|, x > 2});
        double y6 = calculateProblem6(x, a, b);
        printResult(6, x, y6, y = {a * lg(x^2), x <= -1; (b + x^2) / (x^2 + a), x > -1});
        double y10 = calculateProblem10(x, a, b);
        printResult(10, x, y10,10: y = {sqrt(e^x - 1), x <= 0; 1 / (x^2 + a), x > 0});
        double y12 = calculateProblem12(x, a, b);
        printResult(12, x, y12,12: y = {2x^2 + cos(bx), x <= 1; e^x + lg(x^2), x > 1});
        double y14 = calculateProblem14(x, a, b);
        printResult(14, x, y14, 14: y = {0.2x^2 + [bx + ln|x + 3|], x <= -1; bx^2 + ln(x + 3), x > -1});
    }
    public static void printResult(int taskNumber, double x, double y, String description) {
        System.out.println(description);
        System.out.printf("x = %.2f, y = %.2f%n%n", x, y);
    }
    public static double calculateProblem2(double x, double a, double b) {
        if (x > 0)
            return ((a + 1) / 2) * Math.exp(x);
        else
            return Math.cos(b * x + 1);
    }
    public static double calculateProblem4(double x, double a, double b) {
        if (x <= 2)
            return (a + x * x) / (b + Math.log(Math.abs(x) + 1));
        else
            return Math.exp(x) + Math.log(Math.abs(x));
    }
    public static double calculateProblem6(double x, double a, double b) {
        if (x <= -1)
            return a * Math.log10(x * x);
        else
            return (b + x * x) / (x * x + a);
    }
    public static double calculateProblem10(double x, double a, double b) {
        if (x <= 0)
            return Math.sqrt(Math.exp(x) - 1);
        else
            return 1 / (x * x + a);
    }
    public static double calculateProblem12(double x, double a, double b) {
        if (x <= 1)
            return 2 * x * x + Math.cos(b * x);
        else
            return Math.exp(x) + Math.log10(x * x);
    }
    public static double calculateProblem14(double x, double a, double b) {
        if (x <= -1)
            return 0.2 * x * x + (b * x + Math.log(Math.abs(x + 3)));
        else
            return b * x * x + Math.log(x + 3);
    }
}