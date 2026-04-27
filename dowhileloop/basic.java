package codingFondation.dowhileloop;

import java.util.Scanner;

public class basic {

    //this class will contain the basic concepts of do while loop in java for beginners to learn.

    //1. syntax of do while loop
    //the syntax of do while loop is as follows:
    //do{
    //  // //statements to be executed}
    //while(condition);

   //advantages of do while loop;
   // 1. it will execute the statements at least once even if the condition is false.
   // 2. it is useful when we want to execute the statements at least once and then check the condition;
   // 
   //disadvantages of do while loop
   // 1. it may lead to infinite loop if the condition is always true.
   // 2. it may lead to unexpected behavior if the condition is not properly defined
   // 

   //print all numbers from 1 to 10 using do while loop
   public static void printNumbers(){
    int i = 1; 
    do{
        System.out.println("" + i);
        i++;
    }
    while(i <= 10);
   }

   //print mumplication numbers of given number using do while loop
   public static void printMultiplicationTable(int n){
    int i = 1;
    do{
        System.out.println("multiplication of " + n + " and " + i + " is " + (n*i));
        i++;
    }
    while(i <= 10);
   }

   //keep taking input from user until user enters a 0 and sum all the numbers entered by user using do while loop
public static void sumNumbers(){
    int sum = 0;
    int n = 0;
    do{
        System.out.println("enter a number (0 to stop): ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        sum += n;
        
    }
    while(n != 0);
    System.out.println("the sum of all numbers entered by user is: " + sum);
}

//keep taking input from user until user until enter 0 and , then print largest number entered by user using do while
public static void largestNumber(){
    int largest = Integer.MIN_VALUE;
    int n = 0;
    do{
        System.out.println("enter a number (0 to stop): ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        if(n > largest){
            largest = n;
        }

    }
    while(n != 0);
    System.out.println("the largest number entered by user is: " + largest);
}

//count and print the number of digits in the given number using do while loop
public static void countDigits(int n){
    int count = 0;
    do{
        n = n / 10;
        count++;

    }
    while(n !=0);
    System.out.println("the number of digits in the given number is: " + count);
}

//reverse a given number using do while loop
public static void reverseNumber(int n){
    int reverse = 0;
    do{
        int digit = n % 10;
        reverse = reverse * 10 + digit;
        n = n / 10;

    }
    while(n != 0);
    System.out.println("the reverse of the given number is: " + reverse);


}

//check the whether the given number is palindrome 
public static void checkPalindrome(int n){
    int original = n;
    int reverse = 0;
    do{
        int digit = n % 10;
        reverse = reverse * 10 + digit;
        n = n /10;
    }
    while(n != 0);{
    if(original == reverse){
        System.out.println("the given number is palindrome");
    }
    else{
        System.out.println("the given number is not palindrome");
    }
    }
}

//check whether the given number is armstrong number or not using do while loop
//an armstrong number is a number that is equal to the sum of its own digits raised to the power of the number of digits. for example 153 is an armstrong number because 1^3 + 5^3 + 3^3 = 153
//give suggestions
public static void checkArmstrong2(int n){
    int original = n; //to store the original number
    int sum = 0; //to store the sum of the digits raised to the power of the number of digits
    int count = 0; //to store the number of digits in the given number

    do{
        int digit = n % 10; //to get the last digit of the number
        sum += Math.pow(digit,3); //to add the cube of the digit to the sum
        n = n /10; //to remove the last digit from the number
        count++; //to increment the count of digits

    }
    while(n != 0);{//to check whether th
        if(original == sum){
            System.out.println("the given number is armstrong number");
        }
        else{
            System.out.println("the given number is not armstrong number");
        }
        }
        
    
}


//calcualte and print the factorial of a given number using do while loop
public static void factorial(int n){
    int factorial = 1;
    do{
        factorial *= n;
        n--;

    }
    while(n>0);
    System.out.println("the factorial of the given number is:" + factorial);
}

//print the fibonacci series up to n terms using do while loop
//the fibonacci series is a series of numbers in which each number is the sum of 
// the two preceding ones, usually starting with 0 and 1. for example, the first 10 
// terms of the fibonacci series are: 0,1,1,2,3,5,8,13,21,34,
public static void fibonacci(int n){
    int a = 0;//to store the first term of the fibonacci series
    int b = 1;//to store the second term of the fibonacci series
    int count = 0;//to store the count of terms in the fibonacci series

    do{
        System.out.println("" + a); //to print the current term of the fibonacci series
        int c = a + b; //to calculate the next term of the fibonacci series
        a = b; //to update the first term of the fibonacci series
        b = c; //to update the second term of the fibonacci series
        count++; // to increment the count of terms in the fibonacci series
    }
    while(count < n); //to check whether the count of terms in the fibonacci series is less than n
    
}

//find the hcf of a given the give number using do while loop
//hcf is highest common factor of two numbers. it is the largest number
//  that divides both numbers without leaving a remainder. for example, 
// the hcf of 12 and 15 is 3 because 3 is the largest number that divides 
// both 12 and 15 without leaving a remainder.

//hcf is highest common factor of 
public static void hcf(int a, int b){
    int hcf = 1; //to store the hcf of the given numbers
    int i = 1; //to store the current number to check whether it is a common factor of the given numbers
    do{
        if(a % i == 0 && b % i == 0){
            hcf = i; //to update the hcf of the given numbers


        }
    }
    while(i <= a && i <= b); //to check whether the current number is less than or equal to both numbers
    System.out.println("the hcf of the given numbers is: " + hcf);
}


//fins lcm of two given numbers using do while loop
//lcm is least common multiple of two numbers. it is the smallest number that is a multiple of both numbers. for example, the lcm of 12 and 15 is 60 because 60 is the smallest number that is a multiple of both 12x and 15
public static void lcm(int a, int b){
    int lcm = 1; //to store the lcm of the given numbers
    int i = 1; //to store the current number to check whether it is a common multiple of the given numbers
    do{
        if(i % a == 0 && i % b == 0){
            lcm = i; //to update the lcm of the given numbers

        }
    }
    while(i <= a * b); //to check whether the current number is less than or equal to the product of the given numbers
    System.out.println("the lcm of the given numbers is:" + lcm);
}


//
public static void checkArmstrong(int n){
    int original = n;
    int sum = 0;
    int count = 0;


    do{
        int digit = n % 10;
        sum += Math.pow(digit,3);
        n = n /10;
        count++;

        
    }
    while(n != 0);{
        if(original == sum){
            System.out.println("the given number is armstrong number");
        }
        else{
            System.out.println("the given number is not armstrong number");
        }

    }
}


//calciulate factorial of a given number using do while loop
public static void factorial2(int n){
    int factorial = 1;
    do{
        factorial *= n;
        n--;
    }
    while(n > 0);
    System.out.println("the factorial of the given number is:" + factorial);
}

//print the fibonacci series up to n terms using do while loop
//fibonacci series is a series of numbers in which each number is the sum of the two preceding ones, usually starting with 0 and 1. for example, the first 10 terms of the fibonacci series are: 0,1,1,2,3,5,8,13,21,
public static void fibonacci2(int n){
    int a = 0;
    int b = 1;
    int count = 0;
    do{
        System.out.println("" + a);
        int c = a + b;
        a = b;
        b = c;
        count++;
    }
    while(count < n);

}

//find the hcf of the given number using do while loop
public static void hcf2(int a, int b){
    int hcf = 1;
    int i = 1;
    do{
        if(a % i == 0 && b % i == 0){
            hcf = i;

        }
        i++;
    }
    while(i <= a && i <= b);
    System.out.println("the hcf of the given numbers is: " + hcf);
}


//create a menu driven program to perform choose the operation and perfrom the operation using do while loop
public static void menuDrivenProgram(){
    int choice = 0;
    do{
        System.out.println("menu:");
        System.out.println("1.print numbers from 1 to 10");
        System.out.println("2.print multiplication table of a given number");
        System.out.println("3.sum of numbers entered by user");
        System.out.println("4.largest number entered by user");
        System.out.println("5.count digits in a given number");
        System.out.println("6.reverse a given number");
        System.out.println("7.check whether the given number is palindrome or not");
        System.out.println("8.check whether the given number is armstrong number or not");
        System.out.println("9.calculate factorial of a given number");
        System.out.println("10.print fibonacci series up to n terms");
        System.out.println("11.find hcf of two given numbers");
        System.out.println("12.find lcm of two given numbers");
        System.out.println("13.exit");
        System.out.println("enter your choice: ");
        Scanner sc = new Scanner (System.in);
        choice = sc.nextInt();
        switch(choice){
            case 1:
                printNumbers();
                break;
            case 2:
                System.out.println("enter a number: ");
                int n = sc.nextInt();
                printMultiplicationTable(n);
                break;
            case 3:
                sumNumbers();
                break;
            case 4:
                largestNumber();
                break;
            case 5:
                System.out.println("enter a number: ");
                int num = sc.nextInt();
                countDigits(num);
                break;
            case 6:
                System.out.println("enter a number: ");
                int number = sc.nextInt();
                reverseNumber(number);
                break;
            case 7:
                System.out.println("enter a number: ");
                int num1 = sc.nextInt();
                checkPalindrome(num1);
                break;
            case 8:
                System.out.println("enter a number: ");
                int num2 = sc.nextInt();
                checkArmstrong(num2);
                break;
            case 9:
                System.out.println("enter a number: ");
                int num3 = sc.nextInt();
                factorial(num3);
                break;
            case 10:
                System.out.println("enter the number of terms: ");
                int num4 = sc.nextInt();
                fibonacci(num4);
                break;
            case 11:
                System.out.println("enter first number: ");
                int num5 = sc.nextInt();
                System.out.println("enter second number: ");
                int num6 = sc.nextInt();
                hcf(num5, num6);
                break;
            case 12:
                System.out.println("enter first number: ");
                int num7 = sc.nextInt();
                System.out.println("enter second number: ");
                int num8 = sc.nextInt();
                lcm(num7, num8);
                
        }
    }
    while(choice != 13);
    System.out.println("thank you for using the program");
}



//how scaner used in java
//import java.util.Scanner; globaly at the top of the file
//Scanner sc = new Scanner(System.in); create an object of scanner class
//int n = sc.nextInt(); to take input from user

   
   public static void main(String[] args){
    printNumbers();
    printMultiplicationTable(9);

   }

}
