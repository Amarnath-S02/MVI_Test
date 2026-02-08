import java.util.ArrayList;
import java.util.Scanner;

public class SmallestandLargestWord {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();



        String[] words=s1.split("\\s+");
        String minWord=words[0];
        String maxWord=words[0];

        ArrayList<String> list=new ArrayList<>();

        for(String word:words){
            if(word.length()<minWord.length()){
                minWord=word;
            }

            if(word.length()>maxWord.length()){
                maxWord=word;
            }
        }


        list.add(minWord);
        list.add(maxWord);

        System.out.println(list);
    }
}
