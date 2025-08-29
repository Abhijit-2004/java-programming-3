/*conditional statements*/

//if-else
/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("enter your age");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a>=18)
        {
            System.out.println("you can vote and drive.");
        }
        else {
            System.out.println("you are not eligible!!!!!");
        }
    }
}

 */

//print largest of 2 numbers
/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("enter your numbers");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a<b)
        {
            System.out.println( b + " is greater than " + a);
        }
        else {
            System.out.println( a + " is greater than " + b);
        }
    }
}

 */


// else if

//income tax calculator
/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter your income");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int tax ;
        int income;
        if (a<=500000)
        {
            tax= 0;
        } else if (a>=500000 && a<=1000000) {
            tax = (int) (a*0.2);

        }
        else {
            tax = (int)(a*0.3);
        }
        System.out.println("tax on your income is" + tax);
        income = (a - tax);
        System.out.println("income after  reducing tax is "  + income);
    }

}

 */

//largest number between 3 numbers

/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("enter your numbers");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if(a<b && c<b ){
            System.out.println(  b +" is the greatest number");
        } else if (b<c && a<c) {
            System.out.println(  c +" is the largest number");


        }
        else {
            System.out.println( a+ " is the largest number");
        }
    }
}


 */

//check student is pass or fail
/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("enter your marks");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a<=34){
            System.out.println("student is fail");
        }
        else {
            System.out.println("student is pass");
        }
    }
}

 */

//SWITCH STATEMENT

//menu order

/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("enter your item number");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        switch (number){
            case  1 : {
                System.out.println("samosa");
            }
            case 2 :{
                System.out.println("idli");
            }
            case 3 :{
                System.out.println("panner masala");
            }
            case 4 : {
                System.out.println("tandoor");
            }
            case 5 : {
                System.out.println("biryani");
            }
        }
    }
}

 */

//calculator

import java.util.Scanner;

public  class Main {
    public static void main(String[] args) {
        System.out.println("enter your numbers");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("enter the opertion you want to perform");
        char operator = sc.next().charAt(0);
        switch (operator) {
            case '+': {
                System.out.println("your answer is " + (a + b));
                break;
            }
            case '-': {
                System.out.println("your answer is " + (a - b));
                break;
            }
            case '*': {
                System.out.println("your answer is " + (a * b));
                break;
            }
            case '/': {
                System.out.println("your answer is " + (a / b));
                break;
            }
            case '%': {
                System.out.println("your answer is " + (a % b));
                break;
            }
        }
    }
}