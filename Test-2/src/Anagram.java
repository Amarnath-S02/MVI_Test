import java.lang.reflect.Array;
import java.util.*;

public class Anagram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter thew number of Words:");
        int n=sc.nextInt();
         sc.nextLine();
        String[] words=new String[n];
        System.out.println("Enter the words:");

        for(int i=0;i<n;i++){
            words[i]=sc.nextLine();
        }

        HashMap<String, List<String>> map=new HashMap<>();

         for(String word:words){
             char[] ch=word.toCharArray();

             Arrays.sort(ch);
             String key=new String(ch);

             if(!map.containsKey(key)){
                 map.put(key,new ArrayList<>());
             }

             map.get(key).add(word);
         }

         int listCount=0;

         for(List<String> list:map.values()){
             System.out.println("list-"+listCount++ +":" +
                     list);
         }
    }

}
