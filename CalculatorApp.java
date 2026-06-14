public class CalculatorApp {

    public int add(int a, int b) {
        return a + b;
    }
    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        return a / b;
    }
    
    public int Mod(int a, int b) {
        return a / b;//NEW MOD
    }

    public static void main(String[] args) {

        CalculatorApp c = new CalculatorApp();

        System.out.println(c.add(10,20));
    }
}
