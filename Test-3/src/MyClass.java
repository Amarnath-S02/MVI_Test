import java.util.*;

public class MyClass {
    public static void main(String[] args) {
        HashMap<String, List<String>> map=new HashMap<>();
        System.out.println("Enter the number of String");
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        sc.nextLine();

        String[] words=new String[n];

        System.out.println("Enter a Words:");
        for(int i=0;i<n;i++){
            words[i]=sc.nextLine();
        }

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
            System.out.println("List - "+listCount++ + list);
        }
    }
}
