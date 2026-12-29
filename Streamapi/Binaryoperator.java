package Streamapi;
import java.util.function.IntBinaryOperator;
public class Binaryoperator {
public static void main(String[] agrs) {
	IntBinaryOperator add=(a,b)->a+b;
	System.out.println(add.applyAsInt(10,20));
}
}
