import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Class to implement functionality of calculator.
 *
 *
 */
public class CalculatorEngine {

    private double result = 0;

    public CalculatorEngine() {

    }

    /*Methods to implement calculator functionality*/

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        return a / b;
    }

    public double modulus(double a, double b) {
        return a % b;
    }

    public double switchSign(double a) {
        return a * -1;
    }

    public String updateExpression() {
        return "";
    }

    public List<String> evaluateExpression(List<String> result) {
        double runningTotal = 0;
        for (int i = 0; i < result.size(); i++) {
            System.out.println(i + ": " + result.get(i));
            String str = result.get(i);
            if (str.charAt(0) == '+') {
                try {
                    String str2 = result.get(i + 1);
                    i++;
                    System.out.println(i + ": " + str2);
                    double b = Double.parseDouble(str2);
                    runningTotal = add(runningTotal, b);
                    System.out.println("New total: " + runningTotal);
                } catch (Exception e) {
                    System.out.println("Bad input for +");
                    return result;
                }
            } else if (str.charAt(0) == '-') {
                try {
                    String str2 = result.get(i + 1);
                    i++;
                    System.out.println(i + ": " + str2);
                    double b = Double.parseDouble(str2);
                    runningTotal = subtract(runningTotal, b);
                    System.out.println("New total: " + runningTotal);
                } catch (Exception e) {
                    System.out.println("Bad input for -");
                    return result;
                }
            } else if (str.charAt(0) == 'x') {
                try {
                    String str2 = result.get(i + 1);
                    i++;
                    System.out.println(i + ": " + str2);
                    double b = Double.parseDouble(str2);
                    runningTotal = multiply(runningTotal, b);
                    System.out.println("New total: " + runningTotal);
                } catch (Exception e) {
                    System.out.println("Bad input for x");
                    return result;
                }
            } else if (str.charAt(0) == '/') {
                try {
                    String str2 = result.get(i + 1);
                    i++;
                    System.out.println(i + ": " + str2);
                    double b = Double.parseDouble(str2);
                    runningTotal = divide(runningTotal, b);
                    System.out.println("New total: " + runningTotal);
                } catch (Exception e) {
                    System.out.println("Bad input for /");
                    return result;
                }
            } else if (str.charAt(0) == '%') {
                try {
                    String str2 = result.get(i + 1);
                    i++;
                    System.out.println(i + ": " + str2);
                    double b = Double.parseDouble(str2);
                    runningTotal = modulus(runningTotal, b);
                    System.out.println("New total: " + runningTotal);
                } catch (Exception e) {
                    System.out.println("Bad input for %");
                    return result;
                }

            } else {
                try {
                    runningTotal = Double.parseDouble(str);
                } catch (Exception e) {
                    System.out.println(e + ", (" + str + ")");
                    return result;
                }
            }
            JButton equalSign = new JButton("=");
            equalSign.addActionListener(e -> {
                System.out.println("Action performed using lambda expression!");
            });
        }

        List<String> happy = new ArrayList<>();
        //happy.add(Double.toString(runningTotal));
        return happy;
    }
}
