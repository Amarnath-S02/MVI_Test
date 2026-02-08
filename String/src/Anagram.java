import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();
        System.out.println("Enter a String2:");
        String s2=sc.nextLine();

        if(checkAnagram(s1,s2)){
            System.out.println("the Strings are Anagram.");
        }else{
            System.out.println("the Strings are not Anagram");
        }
    }

    public  static  boolean checkAnagram(String s1,String s2){
        int[] freq=new int[26];
        s1=s1.toLowerCase();
        s2=s2.toLowerCase();

        for(char s:s1.toCharArray()){
            freq[s-'a']++;
        }

        for(char s:s2.toCharArray()){
           freq[s-'a']--;
        }

        for(int num:freq){
            if(num!=0) return false;
        }

        return  true;
    }
}
