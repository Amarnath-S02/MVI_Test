import java.util.*;

public class Q4 {
    public static void main(String[] args) {
        Set<String> set= new LinkedHashSet<>(List.of(
                "abagg415617ahah6",
                "bcdeq789123xyz7",
                "pqrs456789lmno1",
                "xyza987654wqrt2",
                "mnop123456abcd3",
                "ghij567890klmn4",
                "qrst432109uvwx5",
                "lmno876543yzab6",
                "efgh234567ijkl7",
                "uvwx109876pqrs8",
                "ijkl345678mnop9",
                "zabc567890qrst0"
        ));


            List<Integer>  list=new ArrayList<>();
             for(String s:set){
                 int product=1;

                 boolean hasOddDigit = false;

                 for(int i=0;i<s.length()-1;i++){
                     char ch=s.charAt(i);

                 if(Character.isDigit(ch)){

                      int digit=ch-'0';

                      if(digit%2!=0){
                         product*=digit;
                         hasOddDigit = true;
                     }
                    }
                 }

                 list.add(hasOddDigit ? product : 0);
        }

        System.out.println(list);
    }
}
