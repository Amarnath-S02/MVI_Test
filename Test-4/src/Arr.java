public class Arr {
    public static void main(String[] args) {
        int[] arr1={1,1,1,1,1,1,1};
        int[] arr2={1,1,1,1,1,1};

        int[] uniqueArr=removeDuplicates(arr1);
        int[] uniqueArr2=OnlyOnce(arr2);
        printArray(uniqueArr);
        System.out.println("------------");
        printArray(uniqueArr2);
;    }


    public  static  int[] removeDuplicates(int[] arr){
        int[] temp=new int[arr.length];
        int index=0;

        for(int i=0;i< arr.length;i++){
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
        int[] result=new int[index];

        for(int i=0;i<index;i++){
            result[i]=temp[i];
        }

        return  result;
    }

    public static  int[] OnlyOnce(int[] arr){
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
        int[] result=new int[index];

        for(int i=0;i<index;i++){
            result[i]=temp[i];
        }

        return  result;
    }

    public  static void printArray(int[] arr){
       for(int num:arr){
           System.out.println(num);
       }
    }
}
