

// import java.util.Scanner;
// public class swap{
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);
//         int a,b,temp;
      
//         System.out.println("Enter the 1st number:");
//         int a= scanner.nextInt();
//         System.out.println("Enter the 2nd number:");
//         int b= Scanner.nextInt();
       
//         temp = a;
//         a = b;
//         b = temp;

//         System.out.println("after swapping a= +a+ );

//     }
// }


// import java.util.Scanner;
// public class ASCIIval{
//     public static void main(String[] args) {
//         char a;
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a character: ");
//         a = sc.next().charAt(0);
//         int ch = (int) a;
//         System.out.println("Ascii value of "+a+" is :"+ch);
//     }
// }


// area of rectangle

// import java.util.Scanner;
// public class areaofrect{
//     public static void main(String[] args) {
//         double length;
//         double width;
//         Scanner sc = new Scanner (System.in);
//         System.out.println("Enter length: ");
//         length = sc.nextDouble();
//         System.out.println("Enter width: ");
//         width = sc.nextDouble();
//         double area = length*width;
//         System.out.println("Area:"+area);
//         sc.close();
        
//     }
// }

// // max of two numbers 

// public class max2numbers{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num1,num2;
//         System.out.println("Enter number 1: ");
//         num1 = sc.nextInt();
//         System.out.println("Enter number 2: ");
//         num2 = sc.nextInt();
//         if(num1>num2){
//             System.out.println("Number 1 is greater");
//         }else {
//             System.out.println("Number 2 is greater");
//         }
//     }
// }


// max of three numbers 

// public class max3numbers{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num1,num2,num3;
//         System.out.println("Enter number 1: ");
//         num1 = sc.nextInt();
//         System.out.println("Enter number 2: ");
//         num2 = sc.nextInt();
//         System.out.println("Enter number 3: ");
//         num3 = sc.nextInt();
//         if(num1>num2 && num1>num3){
//             System.out.println("Number 1 is greater");
//         }
//         else if(num2>num3 && num2>num1){
//             System.out.println("number 2 is greater");
//         }
//         else{
//             System.out.println("Number 3 is greater");
//         }
//         sc.close();
//         }
//         }

// simple interest

// public class SI{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 
//         float p,r,t;
//         System.out.println("Enter P/ R/ T: ");
//         p = sc.nextFloat();
//         r = sc.nextFloat();
//         t = sc.nextFloat();
//         float si = (p*r*t)/100;
//         System.out.println("Simple Interest:" +si);
//         sc.close();

//     }
// }

// check if a number is divisible by 3 & 7
//  public class divby3and7{
//     public static void main(String[] args) {
//     int num;
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter a number: ");
//     num = sc.nextInt();
//     if(num % 3 == 0 || num % 7 == 0){
//         System.out.println("Number is divisible by 3 and 7");
//         }
//     else if(num % 3 == 0 || num % 7 != 0){
//         System.out.println("Number is divisible by 3 and not by 7");
//         }
//     else if(num % 3 != 0 || num % 7 == 0){
//         System.out.println("Number is divisible by 7 and not by 3");
//         }
//     else {
//     System.out.println("Number is not divisible by 3 and 7");
// }   
// }
// }
 
//  Print Day of week (1-7)

// public class DayofWeek{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//    system.out.println("enter a number from 1 to 7:")
//         int day = sc.nextInt();
//         switch (day) {
//             case 1:
//                 System.out.println("Sunday");
//             break;
//             case 2:
//                 System.out.println("Monday");
//             break;
//             case 3: 
//             System.out.println("Tuesday");
//             break;
//             case 4: 
//             System.out.println("wednesdsay");
//             break;
//             case 5: 
//             System.out.println("thursday");
//             break;
//             case 6: 
//             System.out.println("friday");
//             break;
//             case 7: 
//             System.out.println("saturday");
//             break;
//             default:
//                 throw new AssertionError();
//         }

//     }
// }

//Simple Calculator

// public class SimpleCalculator{
//     public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.println("enter two numbers:");
//     int a = sc.nextInt();
//     int b = sc.nextInt();
//     char operator = sc.next().charAt(0);
//      switch (operator) {
//             case '+':
//                 System.out.println("a+b" + a+b);
//             break;
//             case '-':
//                 System.out.println("a-b" +a-b);
//             break;
//             case '*': 
//             System.out.println("a*b" +a*b);
//             break;
//             case '/': 
//             System.out.println("a/b" +a/b);
//             break;

// }
// }
// }

// conditional statements

// for(initialization;condition;++ --(increament/decreament)

// print odd numbers from 1 to 9

// public class oddnum{
//     public static void main(String[] args) {
//         int i;
//         for(i = 1; i < 10; i++) {
//             System.out.println(i);
//         }
//     }
// }

// public class oddnum{
//     public static void main(String[] args) {
//         int i;
//         for(i = 1; i < 10; i++) {
//             if(i%2!=0){
//             System.out.println(i);
//             }
    
//         }
//     }
// }

// print first 5 multiples of 3

// public class mulof3{
//     public static void main(String[] args) {
//         int i;
//         for(i = 1; i <= 5; i++) {
//             System.out.println(i*3);
//         }
//     }
// }


// Print count down from 5 to 1

// public class countdown{
//     public static void main(String[] args) {
//         int i;
//         for(i = 5; i <= 1; i--) {
//             System.out.println(i);
//         }
//     }
// }

// print square of a number from 1 to 5

// public class square{
//     public static void main(String[] args) {
//         int i;
//         for(i = 1; i <= 5; i++) {
//             System.out.println(i*i);
//         }
//     }
// }

// print your name 5 times 

// public class square{
//     public static void main(String[] args) {
//         int i;
//         for(i = 1; i <= 5; i++) {
//             System.out.println("Aditya");
//         }
//     }
// }

// Print character A to E
// print table of 13

// public class table{
//     public static void main(String[] args) {
//         int i;
//         for(i = 1; i <= 10; i++) {
//             System.out.println("13 * " +i+ " = " +i*13);
//         }
        
//        int j=1;
//         while(j<=10){
//         System.out.println("14 * " +j+ " = " +j*14);
//         j++;
//         }
        
//        int k=1;
//        do { 
//            System.out.println("16 *" +k+ " = " +k*16);
//        } while (k<=10);

//     }
// }