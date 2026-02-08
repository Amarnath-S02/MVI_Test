import  java.util.Scanner;
public class palindrom {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String:");
        String word=sc.nextLine();

        if(checkPalindrom(word)){
            System.out.println("Given word is palindrome..!");
        }else{
            System.out.println("Given Word is not a palindrome..!");
        }
    }

    public  static  boolean checkPalindrom(String word){
        int left=0;
        int right=word.length()-1;
        word=word.toLowerCase();
        while (left<right){
            if(word.charAt(left)!=word.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return  true;
    }
}
