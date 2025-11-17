package ie.atu;

public class Calculator {

    public int add(int firstNum,int SecondNum)
    {
        if(firstNum >= Integer.MAX_VALUE || SecondNum >= Integer.MAX_VALUE){
            throw new ArithmeticException("Value out of range");
        }
        return firstNum+SecondNum;
    }

    public int sub(int firstNum,int SecondNum)
    {
        if(firstNum <= Integer.MIN_VALUE || SecondNum <= Integer.MIN_VALUE){
            throw new ArithmeticException("Value out of range");
        }
        return firstNum-SecondNum;
    }

    public int mul(int firstNum,int SecondNum)
    {
        if(firstNum >= Integer.MAX_VALUE || SecondNum >= Integer.MAX_VALUE){
        throw new ArithmeticException("Value out of range");
    }
        return firstNum*SecondNum;
    }

    public int div(int firstNum,int SecondNum)
    {
        if(SecondNum == 0){
            throw new ArithmeticException("Value out of range");
        }
        return firstNum/SecondNum;
    }
}
