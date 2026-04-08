package com.balafamily.first;
import java.util.Scanner;
public class First 
{
    public static void main(String[] args) 
    {
        //variables declaration
        double num1; 
        double num2;
        double Sum;
        double Diff;
        double Mult;
        double Div;
        
        //Input 
        Scanner scnNum = new Scanner(System.in);
        
        System.out.print("Enter the first number: ");//Creates an object that reads user input from keyboard
        num1=scnNum.nextDouble();
        System.out.print("Enter the second number: ");//Creates an object that reads user input from keyboard
        num2=scnNum.nextDouble();
        
        //Calling upon the different methods
        Sum = Addition(num1, num2);//Call the Addition method
        Diff= Difference(num1, num2);//Call the Difference method
        Mult= Multiplication(num1, num2);//Call the Multiplication method
        
        //Output
        System.out.println("-------------------------------------");
        System.out.println("Sum of Number1 and Number2 is: " + Sum);
        System.out.println("Difference of Number1 and Number2 is: " + Diff);
        System.out.println("Multiplication of Number1 and Number2 is: " + Mult);
        if (num2==0)
        {
            System.out.println("Dividing by zero is not allowed");
        }
        else
        {
            Div= Division(num1, num2);//Call the Division method
            System.out.println("Division of Number1 and Number2 is: " + Div);
        }
    }
    //Method that calculates the sum of inputted numbers
    public static double Addition(double a, double b)
    {
        double sum = a + b;
        return sum; 
    }
    
    //Method that calculates the difference of inputted numbers
    public static double Difference(double c, double d)
    {
        double sum = c - d;
        return sum; 
    }
    
    //Method that calculates the multiplication of inputted numbers
    public static double Multiplication(double m, double n)
    {
        double sum = m * n;
        return sum; 
    }
    
    //Method that calculates the didvision of inputted numbers
    public static double Division(double x, double y)
    {
        double sum = x / y;
        return sum; 
    }
}
