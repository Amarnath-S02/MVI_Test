import java.util.Scanner;

public class CountAlphabets {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String:");
        String str=sc.nextLine();

        int count=0;
        for(char ch:str.toCharArray()){
            if(Character.isLetter(ch)){
                count++;
            }
        }

        System.out.println(count);
    }
}
