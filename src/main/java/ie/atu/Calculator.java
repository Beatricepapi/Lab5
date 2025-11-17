package ie.atu;

public class Calculator {

    public int add(int firstNum,int SecondNum)
    {
        if(firstNum >= Integer.MAX_VALUE || SecondNum >= Integer.MAX_VALUE)
        throw new ArithmeticException("Number can not be greater than or equal to Integer.MAX_VALUE");

        int result = firstNum+SecondNum;
        return result;
    }
}
