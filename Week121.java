
package weekproject12;

public class Week121 {
    static void divideNumbers(int a, int b) {
        int result = a / b; 
        System.out.println("Result = " + result);
    }
    public static void main(String[] args) {
        for (int i = 3; i >= -1; i--) {
            try {
                System.out.println("Dividing 10 by " + i);
                divideNumbers(10, i);   
            } catch (ArithmeticException e) {
                System.out.println("Exception caught: Cannot divide by zero!");
            }
        }
        System.out.println("Program executed successfully.");
    }
}
