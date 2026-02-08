import java.util.Scanner;

public class RemoveCharactersExceptAlphapets {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();

        StringBuilder sb=new StringBuilder();
        for(char ch:s1.toCharArray()){
            if(Character.isLetter(ch)){
                sb.append(ch);
            }
        }

        System.out.println(sb);
    }
}
