package codingFondation.whileloop;

public class basic {


    //class is bluprint of an object and object is an instance of a class
    
    //while loop is a control flow statement that allows code to be executed repeatedly based on a given boolean condition. The while loop can be thought of as a repeating if statement. The syntax of a while loop is:

    

    //while(condition){
        //code to be executed
    //}

    //print numbers from 1 to 10 using while loop

    public static void printNumbers(int n){
        int i =1;
        while(i<=n){
            System.out.println("number up to " + n + " is " + i);
            i++;
        }
    }

    //print no 10 to 1 reverse order using while loop
    public static void printNumbersReverse(int n){
        int i = n;
        while(i>=1){
            System.out.println("number up to " + n + " is " + i);
            i--;
        }
    }

    //print even numbers from 1 to 10 using while loop
    public static void printEvenNumbers(int n){
        int i = 1;
        while(i<=n){
            if(i%2==0){
                System.out.println("even number up to " + n + " is " + i);

            }
            i++;


        }
    }


    //print odd numbers from 1 to 10 using while loop
    public static void printOddNumbers(int n){
        int i = 1;
        while(i<=n){
            if(i%2!=0){
                System.out.println("odd number up to " + n + " is " + i);

            }
            i++;
        }
    }

    //calculate the sum of first n natural numbers using while loop
    public static int sumOfNaturalNumbers(int n){ //method is satic because we are calling it from main return type int 
        int sum = 0;
        int i = 1;
        while(i<=n){
            sum += i; // sum = sum + i;
           i++;
        }
        return sum;

    }





    //print multiplication table of a number using whiel loop
    public static void printMultiplicationTable(int n){
        int i =1;
        while(i<=10){
            System.out.println(n + " x" + i + " =" + n*i);
            i++;
        }
    }

    //calculate the sum of even numbers from 1 to n using while loop
    public static int sumOfEvenNumbers(int n){
        int sum = 0;
        int i = 1;
        while(i<=n){
            if(i%2==0){  //i%2 calculate the remainder when i is divided by 2 if the remainder is 0 then it is even number
                sum += i; // sum = sum + i;

            }
            i++;

        }
        return sum;
    }



    //calculate the sum of odd numbers from 1 to n using while loop
    public static int sumOfOddNumbers(int n){
        int sum = 0;
        int i = 1;
        while (i <= n) {
            if (i % 2 != 0) { //i%2 calculate the remainder when i is divided by 2 if the remainder is not 0 then it is odd number
                sum += i; // sum = sum + i;
            }
            i++;
        }
        return sum;
    }

    //calculate the factorial of a number using while loop
    //factorial of a number n is the product of all positive integers less than or equal to n
    //example factorial of 5 is 5*4*3*2*1 = 120
    public static int factorial(int n){
        int fact = 1;
        int i = 1;
        while(i<=n){
            fact *= i; // fact = fact * i;
            i++;
        }
        return fact;
    }


   //find digit in a numbers using while loop
    public static void findDigits(int n){
        int count = 0;
        while(n>0){
            n = n/10; // n = n/10 will remove the last digit from the number\
            count++; // count = count + 1;
        }
        System.out.println("number of digits in the number is " + count);
    }

    //check the given number is palindrome or not using while loop
    public static boolean isPalindrome(int n){
        int original = n; //original number is stored in a variable to compare with the reversed number
        int reversed = 0;
        while(n>0){
            int digit = n%10; // n%10 will give the last digit of the number
            reversed = reversed * 10 + digit; //reversed number is calculated by multiplying the previous reversed number by 10 and adding the last digit
            n = n/10; // n = n/10 will remove the last digit from the number
        }
        return original == reversed; // if original number is equal to the reversed number then it is a palindrome number
    }

 //reverse a number using while loop and print
 public static int reverseNumber(int n){
    int reversed = 0;
    while (n > 0) {
        int digit = n % 10; // n%10 will give the last digit of the number
        reversed = reversed * 10 + digit; //reversed number is calculated by multiplying the previous reversed number by 10 and adding the last digit
        n = n / 10; // n = n/10 will remove the last digit from the number
    }
    System.out.println("reversed number is " + reversed);
    return reversed;
 }

 //find and print the sum of digits in a number using while loop
 public static int sumOfDigits(int n){
   int sum = 0;
   while (n>0) {
    int digit = n%10; // n%10 will give the last digit of the number
    sum += digit; // sum = sum + digit;
    n = n/10; // n = n/10 will remove the last digit from the number
    
   } return sum;

 }

 //check the given number is armstrong number or not using while loop
    public static boolean isArmstrong(int n){
        int original = n; //original number is stored in a variable to compare with the calculated armstrong number
        int sum = 0;
        while (n>0) {
            int digit = n%10; // n%10 will give the last digit of the number
            sum += Math.pow(digit,3); // sum = sum + digit^3; armstrong number is calculated by adding the cube of each digit of the number
            n = n/10; // n = n/10 will remove the last digit from the number
            
        }
        return original == sum; // if original number is equal to the calculated armstrong number then it is an armstrong number
    }


    //check the given number is perfect number or not using while loop
    //perfect number is a number that is equal to the sum of its proper divisors
    public static boolean isPerfect(int n){
        int sum = 0; // sum of proper divisors is stored in a variable
        int i = 1; // i is initialized to 1 because 1 is the smallest proper divisor of any number
        while(i < n){ // while loop will run until i is less than n because we are finding proper divisors of n
            if(n % i == 0){
                sum += i; // sum = sum + i; if i is a proper divisor of n then it is added to the sum of proper divisors
            }
            i++;
        }
        return sum == n; // if sum of proper divisors is equal to the original number then it is a perfect number
    }

    //print all prime numbers up to n using while loop
    public static void printPrimeNumbers(int n){
        int i = 2; // i is initialized to 2 because 2 is the smallest prime number
        while(i <= n){
            boolean isPrime = true; // isPrime is a boolean variable that is used to check whether the number is prime or not
            int j = 2; // j is initialized to 2 because we are checking whether i is divisible by any number from 2 to i-1
            while(j < i){
                if(i % j == 0){ // if i is divisible by j then it is not a prime number
                    isPrime = false; // isPrime is set to false if i is divisible by j
                    break; // break statement is used to exit the inner while loop if i is divisible by j
                }
                j++; // j is incremented to check the next number
            }
            if(isPrime){
                System.out.println("prime number up to " + n + " is " + i); // if i is a prime number then it is printed
            }
            i++;
        }
    }


    //print all fibonacci numbers up to n using while loop
    //fibonacci number is a number that is the sum of the two preceding numbers in the sequence
    //example 0,1,1,2,3,5,8,13,21,34,55,89,144
// mathas == 0+1=1, 1+1=2, 1+2=3, 2+3=5, 3+5=8, 5+8=13, 8+13=21, 13+21=34, 21+34=55, 34+55=89, 55+89=144
public static void printFibonacciNumbers(int n){
    int a = 0; // a is initialized to 0 because 0 is the first number in the fibonacci sequence
    int b = 1; // b is initialized to 1 because 1 is the second number in the fibonacci sequence
    while(a <= n){
        System.out.println("fibonacci number up to " + n + " is" + a); // a is printed because it is the current number in the fibonacci sequence
        int temp = a; // temp is used to store the value of a before it is updated
        a = b; // a is updated to the value of b because the next number in the fibonacci sequence is the sum of the two preceding numbers
        b = temp + b; // b is updated to the sum of temp and b because the next number in the fibonacci sequence is the sum of the two precedinng numbers

    }
}


//check the given number is prime number or not using while loop
public static boolean isPrime(int n){
    if(n <= 1){
        return false; // if n is less than or equal to 1 then it is not a prime number

    }
    int i = 2; // i is initialized to 2 because we are checking whether n is divisible by any number from 2 to n-1
    while(i < n){
        if(n % i == 0){
            return false; // if n is divisible by i then it is not a prime number

        }
        i++; // i is incremented to check the next number
    }
    return true; // if n is not divisible by any number from 2 to n-1 then it is a prime number
}

//find and print the sum of the fibonacci numbers up to n using while loop
public static int sumOfFibonacciNumbers(int n){
    int a = 0; // a is initialized to 0 because 0 is the first number in the fibonacci sequence
    int b = 1; // b is initialized to 1 because 1 is the second number in the fibonacci sequence 
    int sum = 0; // sum is initialized to 0 because we are calculating the sum of the fibonacci numbers
    while(a <= n){
        sum += a; // sum = sum + a; a is added to the sum because it is the current number in the fibonacci sequence
        int temp = a; // temp is used to store the value of a before it is updated
        a = b;// a is updated to the value of b because the next number in the fibonacci sequence is the sum of the two preceding numbers
        b = temp + b; // b is updated to the sum of temp and b because the next number in the fibonacci sequence is the sum of the two preceding numbers
    }
    return sum; // the sum of the fibonacci numbers up to n is returned
}

//print the square of each number from 1 to n using while loop
public static void printSquareOfNumbers(int n){
    int i = 1; // i is initialized to 1 because we are printing the square of each number from 1 to n
    while(i <= n){
        System.out.println("square og" + i + " is" + i*i); // the square of i is printed because it is the current number in the loop
        i++; // i is incremented to check the next number
    }


}

//print all the numbers a to b that are divisible by 3 using while loop
public static void printNumbersDivisibleBy3(int a, int b){
    int i = a;  // i is initialized to a because we are printing the numbers from a to b
    while(i <= b){
        if(i % 3 == 0){ // if i is divisible by 3 then it is printed
            System.out.println("number between " + a + " and " + b + " that are divisible by 3 is " + i);
        }
        i++; // i is incremented to check the next number
    }
}

//print all factors of a given number n using while loop
public static void printFactors(int n){
    int i = 1; // i is intialized to 1 because we are printing the factors of n from 1 to n
    while(i <= n){
        if(n % i == 0){ // if n is divisible by i then it is a factor of n
            System.out.println("factors of " + n + " is" + i);
        }
        i++; //i is incremented to check the next number
    }
}

//find and print all factors  sum  of a given number n using while loop
public static int sumOfFactors(int n){
    int sum = 0; // sum is initialized to 0 because we are calculating the sum of the factors of n 
    int i = 1; // i is initialized to 1 because we are checking the factors of n from 1 to n
    while(i <= n){
        if(n%i == 0){// if n is divisible by i then it is a factor of n
            sum += i; // sum = sum + i; if i is a factor of n then it is added to the sum of the factors of n
           i++; // i is incremented to check the next number 

        }

    }
    return sum; // the sum of the factors of n is returned
}

//find hcf highest common factor of two numbers a and b using while loop
public static int hcf(int a, int b){
    int hcf = 1; // hcf is initialized to 1 because the highest common factor of any two numbers is at least 1

    int i = 1; // i is initialized to 1 because we are checking the factors of a and b from 1 to the minimum of a and b
    while(i <= a && i <= b){
        if(a % i == 0 && b % i == 0){ // if i is a factor of both a and b then it is a common factor of a and b
            hcf = i; // hcf is updated to the value of i because it is the highest common factor found so far
        }
        i++; // i is incremented to check the next number
    }
    return hcf; // the highest common factor of a and b is returned
}

//find lcm lowest common multiple of two numbers a and b using while loop
public static int lcm(int a, int b){
    int lcm = 1; // lcm is initialized to 1 because the lowest common multiple of any two numbers is at least 1
    int i = 1; // i is initialized to 1 because we are checking the multiples of a and b from 1 to the product of a and b
    while(i <= a * b){
        if(i % a == 0 && i % b == 0){ // if i is a multiple of both a and b then it is a common multiple of a and b
            lcm = i; // lcm is updated to the value of i because it is the lowest common multiple found so far
            break; // break statement is used to exit the loop once the lowest common multiple is found
        }
        i++; // i is incremented to check the next number
    }
    return lcm; // the lowest common multiple of a and b is returned
}

//find the smalled digit in a given number n using while loop
public static int smallestDigit(int n){
    int smallest = 9; // smallest is initialized to 9 because the smallest digit in any number is at least 0 and at most 9
    while(n > 0){
        int digit = n % 10; // n%10 will give the last digit of the number
        if(digit < smallest){// if the current digit is smaller than the smallest digit found so far then it is updated to the value of smallest
            smallest = digit;

        }
        n = n / 10; // n = n/10 will remove the last digit from the number
    }
    return smallest; // the smallest digit in n is returned
}


//find the largest digit in a given number n using while loop
public static int largestDigit(int n){
    int largest = 0; // largest is initialized to 0 because the largest digit in any number is at least 0 and at most 9
    while(n > 0){
        int digit = n % 10 ; // n%10 will give the last digit of the number
        if(digit > largest){ // IF the current digit is larger than the largest digit found so far then it is updated to the value of largest
            largest = digit;
        }
        n = n / 10; // n = n/10 will remove the last digit from the number
    }
    return largest; // the largest digit in n is returned
}


    
    public static void main(String[] args){
        //print numbers from 1 to 10 using while loop
        printNumbers(10);

        //print no 10 to 1 reverse order using while loop
        printNumbersReverse(10);

        //print even numbers from 1 to 10 using while loop
        printEvenNumbers(10);

        //print odd numbers from 1 to 10 using while loop
        printOddNumbers(10);


        //print multiplication table of a number using whiel loop
        printMultiplicationTable(3);


        //calculate the sum of first n natural numbers using while loop
        System.out.println("sum of first 10 natural numbers is " + sumOfNaturalNumbers(10));

        //calculate the sum of even numbers from 1 to 10 using while loop
        System.out.println("sum of even numbers from 1 to 10 is " + sumOfEvenNumbers(10));

        //calculate the sum of odd numbers from 1 to 10 using while loop
        System.out.println("sum of odd numbers from 1 to 10 is " + sumOfOddNumbers(10));

        //calualte digit in a number using while loop
        //
        findDigits(123);


        //check the given number is palindrome or not using while loop
        System.out.println("the given numbers is palindrome" + isPalindrome(121));


        //reverse a number using while loop and print
        System.out.println("the reversed number is " + reverseNumber(1234));

        //chack the given number is armstrong number or not using while loop
        System.out.println("the given number is armstrong number " + isArmstrong(153));

        //check the give number is perfect number or not using while loop
        System.out.println("the given number is perfect number " + isPerfect(6));
    }

    //palindrome number is a number that is the same when reversed
    //febonacci number is a number that is the sum of the two preceding numbers in the sequence
    //armstrong number is a number that is equal to the sum of the cube of its digits
    //perfect number is a number that is equal to the sum of its proper divisors
    //prime number is a number that is grater than 1 and is only divisible by 1 and itself
    //hcf is the highest common factor of two numbers
    //lcm is the lowest common multiple of two numbers

}




