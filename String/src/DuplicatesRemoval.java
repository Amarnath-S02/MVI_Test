import java.util.Scanner;

public class DuplicatesRemoval {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String1:");
        String s1=sc.nextLine();

        char[] a1Arr=s1.toCharArray();

        int index=0;
        char[] temp=new char[a1Arr.length];

        for(int i=0;i<temp.length;i++){
            boolean isOccur=false;
            for(int j=0;j<a1Arr.length;j++){
                if(a1Arr[i]==temp[j]){
                    isOccur=true;
                    break;
                }
            }

            if(!isOccur){
                temp[index++]=a1Arr[i];
            }
        }

        char[] newArr=new char[index];

        for(int i=0;i<index;i++){
            newArr[i]=temp[i];
        }
        System.out.println(new String(newArr));
    }
}
