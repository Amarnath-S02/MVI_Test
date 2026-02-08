import java.util.*;

public class Q$ {
    public static void main(String[] args) {
        Set<String> set=new LinkedHashSet<>(List.of(
                "bagg135ahah6",
                "xyt98712abcde34",
                "qwe123rty456asd",
                "zxc987poi654lkj",
                "abc456def789ghi",
                "mnb321vfr654tyu",
                "poi987lkj654mnb",
                "rty123uio456asd",
                "lkj987mnb654vfr",
                "asd456qwe789zxc",
                "uio321rty654qwe",
                "vfr8tgb64yhn"
        ));
        Iterator<String> it= set.iterator();
        ArrayList<Integer> list=new ArrayList<>();
        while (it.hasNext()){
            String s=it.next();
            int product=1;
            boolean hasOdddigit=false;
            for(char ch:s.toCharArray()){
                int digit=ch-'0';

                if(Character.isDigit(ch)){
                    if(digit%2!=0){
                        product*=digit;
                        hasOdddigit=true;
                    }
                }

            }
            list.add( hasOdddigit ? product:0);
        }
        System.out.println(list);
    }
}
