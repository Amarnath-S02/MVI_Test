import java.util.HashMap;
import java.util.Scanner;

public class RemoveCharcater {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();
        System.out.println("Enter a String 2");
        String s2=sc.nextLine();

        HashMap<Character,Integer> map=new HashMap<>();

        for(char ch:s2.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        StringBuilder sb=new StringBuilder();
        for(char ch:s1.toCharArray()){
            if(!map.containsKey(ch)){
                sb.append(ch);
            }
        }

        System.out.println(sb);
    }
}
