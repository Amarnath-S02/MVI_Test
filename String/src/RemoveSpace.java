import java.util.Scanner;

public class RemoveSpace {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String:");
        String sentence=sc.nextLine();

        sentence=sentence.trim();

        StringBuilder sb=new StringBuilder();
        for(char ch:sentence.toCharArray()){
            if(ch!=' '){
                 sb.append(ch);
            }
        }

        System.out.println(sb);

    }
}
