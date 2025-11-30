package org.example1.My_Maven1;

/**
 * Hello world!
 */
import java.util.*;
public class App {
    public static void main(String[] args) {
//        System.out.println("Hello World!");
    	Scanner sc=new Scanner(System.in);
    	double a,b,res=0;
    	char op;
    	System.out.print("Enter first number: ");
    	a=sc.nextDouble();
    	System.out.print("Enter operator (+, -, *, /): ");
    	op=sc.next().charAt(0);
    	System.out.print("Enter second number: ");
    	switch(op) {
    	case '+': res=a+b; break;
    	case '-': res=a-b;break;
    	case '*': res=a*b;break;
    	case '/': res= b!=0?a/b : Double.NaN;break;
    	default: System.out.println("Invalid operator");
    	}
    	System.out.println("Result: "+res);
    	sc.close();
    }
}
