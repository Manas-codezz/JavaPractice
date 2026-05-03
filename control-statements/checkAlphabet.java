import java.util.Scanner;
// Write a program to check whether an alphabet is uppercase or lowercase.
public class checkAlphabet {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter any alphabet");
        char c=sc.nextLine().charAt(0);
        int d=(int)c;
        if(d>=65 && d<=90){
            System.out.println(c+" is Uppercase alphabet");
        }
        else if (d>=97 && d<=122) {
            System.out.println(c+" is a lowercase alphabet");
        }
        else{
            System.out.println("invalid alphabet!!! enter valid alphabet");
        }
    }
}
