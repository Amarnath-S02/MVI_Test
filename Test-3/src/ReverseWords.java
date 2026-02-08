import java.util.Scanner;

public class ReverseWords {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the String:");
        String str=sc.nextLine();

        int start=0;
        int end= str.length()-1;
       char[] s=str.toCharArray();

        while(start<end){
            if(Character.isDigit(s[start])){
                start++;
            }
            else if(Character.isDigit(s[end])){
                end--;
            }else{
                char temp=s[start];
                s[start]=s[end];
                s[end]=temp;
                start++;
                end--;
            }
        }

        System.out.println(s);
    }
}
