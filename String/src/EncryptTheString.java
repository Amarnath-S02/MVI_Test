import java.util.Scanner;

public class EncryptTheString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();

        int count=0;
        char ch=s1.charAt(0);
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<s1.length();i++){
            if(ch==s1.charAt(i)){
                count++;
            }else{
                sb.append(ch);
                sb.append(count);
                ch= s1.charAt(i);
                count=1;
            }
        }
        sb.append(ch);
        sb.append(count);
        System.out.println(sb.reverse().toString());
    }
}
