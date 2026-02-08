import java.util.Scanner;

public class NonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();
        char ch='\u0000';
        for(int i=0;i<s1.length();i++) {
            int count=0;
            for (int j =0; j < s1.length(); j++) {
                if (s1.charAt(i) == s1.charAt(j)) {
                    count++;
                }
            }

            if(count==1){
                ch=s1.charAt(i);
                break;
            }
        }

        System.out.println(ch);
    }
}
