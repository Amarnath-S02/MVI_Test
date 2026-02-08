import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();

        int sum=0;

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s1.length();i++){


            if(Character.isDigit(s1.charAt(i))){
                sb.append(s1.charAt(i));
            }else{
              if(sb.length()>0) {
                  sum += Integer.parseInt(sb.toString());
                  sb.setLength(0);
              }
            }
        }
        if(sb.length()>0) {
            sum += Integer.parseInt(sb.toString());
        }

        System.out.println(sum);
    }
}
