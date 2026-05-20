package oopprinciples.calculator;

public class Calculator {

    int num1, num2;
    private String message = "This is summary of two numbers";

    public Calculator(int num1FromConstructor, int num2FromConstructor) {
        this.num1 = num1FromConstructor;
        this.num2 = num2FromConstructor;
    }

    public Calculator() { // num1,num2

    }

    public void setNum1(int num) {
        this.num1 = num;
    }

    public void setNum2(int num) {
        this.num2 = num;
    }

    public int getNum1() {
        return num1;
    }

    public int getNum2() {
        return num2;
    }

    public int calculations(String sign) {
        if (sign.equals("+")) {
            return num1 + num2;
        } else if (sign.equals("-")) {
            return num1 - num2;
        } else if (sign.equals("-")) {
            return num1 - num2;
        } else if (sign.equals("*")) {
            return num1 * num2;
        } else if (sign.equals("/")) {
            return num1 / num2;
        } else {
            System.out.println("Please enter a sign that is +,-,*,/");
            return 0;
        }
    }
}