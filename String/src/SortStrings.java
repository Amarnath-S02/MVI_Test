import java.util.Scanner;

public class SortStrings {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s=sc.nextLine();

         char[] s1=s.toCharArray();
        for(int i=0;i<s1.length-1;i++){
            int min=i;
            for(int j=i+1;j<s1.length;j++){
                if(s1[min]>s1[j]){
                    min=j;
                }
            }

            char temp= s1[min];
            s1[min]=s1[i];
            s1[i]=temp;
        }

        System.out.println(new String(s1));
    }
}
