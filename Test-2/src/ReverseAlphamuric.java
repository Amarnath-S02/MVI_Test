import java.util.Scanner;

public class ReverseAlphamuric {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a word:");
        String words=sc.nextLine();

        int left=0;
        int right=words.length()-1;

        char[]  word=words.toCharArray();

        while(left<right){
            if(!Character.isLetter(word[left])){
                left++;
            }else if(!Character.isLetter(word[right])){
                right--;
            }else{

                char temp=word[left];
                word[left]=word[right];
                word[right]=temp;

                left++;
                right--;
            }
        }

        System.out.println(new String(word));
    }
}
