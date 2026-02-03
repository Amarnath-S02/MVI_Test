public class Main {
    public static void main(String[] args) {
        int[] arr={11,22,31,11,23,223,44,22,31};

        int[] uniqueArr1=unique(arr);
        int[] uniqueArr2= OnlyOnce(arr);

        printArray(uniqueArr1);
        System.out.println("-------------");
        printArray(uniqueArr2);

    }

    //Occured Only Once
    public  static int[] OnlyOnce(int[] arr){
        int[] temp=new int[arr.length];
        int index=0;
        for(int i=0;i<arr.length;i++){
            boolean isOccur=false;
            for(int j=0;j<arr.length;j++){
                if(i!=j && arr[i]==arr[j]){
                    isOccur=true;
                    break;
                }
            }
            if(!isOccur){
                temp[index++]=arr[i];
            }
        }

        int[] newArr=new int[index];

        for(int i=0;i<index;i++){
            newArr[i]=temp[i];
        }

       return  newArr;
    }

    public  static  int[] unique(int[] arr){
        int index=0;
        int[] temp=new int[arr.length];

        for(int i=0;i<arr.length;i++){
            boolean isOccur=false;

            for(int j=0;j<arr.length;j++){
                if(arr[i]==temp[j]){
                    isOccur=true;
                    break;
                }
            }

            if(!isOccur){
                temp[index++]=arr[i];
            }
        }

        int[] newArr=new int[index];

        for(int i=0;i<index;i++){
            newArr[i]=temp[i];
        }

        return  newArr;
    }

    public static void printArray(int[] arr){
        for(int num:arr){
            System.out.println(num);
        }
    }
}