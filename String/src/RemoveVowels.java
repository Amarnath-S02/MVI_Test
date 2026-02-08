import java.util.Scanner;

public class RemoveVowels {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String:");
        String sentence=sc.nextLine();

        sentence=sentence.trim();

          StringBuilder sb=new StringBuilder();
            for(char ch:sentence.toCharArray()){
                if(Character.isLetter(ch)){
                    if("AEIOUaeiou".indexOf(ch)==-1){
                        sb.append(ch);
                    }
                }else{
                    sb.append(ch);
                }
            }
        System.out.println(sb.toString());
    }
}
