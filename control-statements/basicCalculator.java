import java.util.Scanner;
// to make a basic calculator which can perform addition, subtraction, multiplication, division and modulus operations on two numbers entered by the user. The user will also select the operation they want to perform using a symbol (+, -, *, /, %). The program will then execute the selected operation and display the result. If the user enters an invalid symbol or tries to divide by zero, the program will display an appropriate error message.
public class basicCalculator {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter first number");
        float a=sc.nextFloat();
        System.out.println("enter second number");
        float b=sc.nextFloat();
        System.out.println("select operation + - * / %");
        String s=sc.next();
        char sign =s.charAt(0);
        if(sign=='+'||sign=='-'||sign=='*'||sign=='/'||sign=='%'){
            switch (sign){
                case '+':{
                    float c=a+b;
                    System.out.println(c);
                    break;
                }
                case '-':{
                    float c=a-b;
                    System.out.println(c);
                    break;
                }
                case '*':{
                    float c=a*b;
                    System.out.println(c);
                    break;
                }
                case '/':{
                    if (b==0){
                        System.out.println("2nd number cannot be 0 in division");
                    }
                    else{
                    float c=a/b;
                    System.out.println(c);
                    break;}
                }
                case '%':{
                    if (b==0){
                        System.out.println("2nd number cannot be 0 in division");
                    }
                    else{
                    float c=a%b;
                    System.out.println(c);
                    break;}
                }
            }
        }
        else {
            System.out.println("enter correct symbol");
        }

    }

}
