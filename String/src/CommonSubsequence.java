import java.util.Scanner;

public class CommonSubsequence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();
        System.out.println("Enter a String2:");
        String s2=sc.nextLine();

        boolean[] freq=new boolean[26];
        s1=s1.toLowerCase();
        s2=s2.toLowerCase();

        for(char ch:s1.toCharArray()){
            freq[ch-'a']=true;
        }

        for(char ch:s2.toCharArray()){
            if(freq[ch-'a']){
                System.out.println("Yes common sub sequence occurs");
                return;
            }
        }

            System.out.println("No common subsequence");

    }
}
