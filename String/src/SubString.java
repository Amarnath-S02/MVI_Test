import java.util.Scanner;

public class SubString {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String1:");
        String s1=sc.nextLine();
        System.out.println("Enter a String2:");
        String s2=sc.nextLine();

        int index=0;
        for(int i=0;i<=s1.length()-s2.length();i++){
            int j=0;
           while(j<s2.length() && s2.charAt(j)==s1.charAt(i+j)){
               j++;
           }
           if(s2.length()==j){
               index=i;
               break;
           }
        }

        System.out.println(index);
    }
}
