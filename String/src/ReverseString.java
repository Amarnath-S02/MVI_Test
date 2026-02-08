import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();

        String reverse="";

        for(int i=s1.length()-1;i>=0;i--){
            reverse+=s1.charAt(i);
        }

        System.out.println(reverse);
    }
}
