import java.util.Scanner;

public class ToggleCase {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();

        StringBuilder sb=new StringBuilder();
        for(char ch:s1.toCharArray()){
            if(Character.isLetter(ch)){
                if(Character.isUpperCase(ch)){
                    sb.append(Character.toLowerCase(ch));
                }else{
                    sb.append(Character.toUpperCase(ch));
                }
            }else{
            sb.append(ch);}
        }
        System.out.println(sb.toString());
    }
}
