import java.util.*;

public class Q4
{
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


    ArrayList<Integer> list=new ArrayList<>();

       for(String s:set){
           ArrayList<Integer> Odddigit=new ArrayList<>();

            for(char ch:s.toCharArray()){
            int digit=ch-'0';
            if(Character.isDigit(ch)){
                if(digit%2!=0){
                    Odddigit.add(digit);
                }
              }
            }

        if(!Odddigit.isEmpty()){
            Odddigit.remove(Odddigit.size()-1);
        }

        int product=1;
        if(Odddigit.size()==0)
        {
            product=0;
        }
        else{
            for(int num:Odddigit){
                product*=num;
            }
        }

            list.add(product);

      }
        System.out.println(list);
    }
}


