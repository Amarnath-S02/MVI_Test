public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr={11,22,33,22,11,22,33,23,45,67,23,45,66,77};

        int[] uniqueArr=removeDuplicates(arr);
        int[] uniqueArr2=OnlyOnce(arr);
        printArr(uniqueArr);
        System.out.println("------------");
        printArr(uniqueArr2);
    }

    public static int[] removeDuplicates(int[] arr){
        boolean[] visited=new boolean[arr.length];
        int[] temp=new int[arr.length];
        int index=0;

        for(int i=0;i<arr.length;i++){
            if(visited[i]) continue;
            temp[index++]=arr[i];

                for(int j=i+1;j<arr.length;j++){
                    if(arr[i]==arr[j]){
                        visited[j]=true;

                    }
                }
        }

        int[] newArr=new int[index];
        for(int i=0;i<index;i++){
            newArr[i]=temp[i];
        }

        return  newArr;
    }

    public  static  int[] OnlyOnce(int[] arr){
        boolean[] visited=new boolean[arr.length];
        int[] temp=new int[arr.length];
        int index=0;


        for(int i=0;i<arr.length;i++){
           if(visited[i]) continue;
           int count=1;
           for(int j=i+1;j<arr.length;j++){
               if(arr[i]==arr[j])
               {
                   visited[j]=true;
                   count++;
               }
           }
           if(count==1){
               temp[index++]=arr[i];
           }

        }

        int[] newArr=new int[index];

        for(int i=0;i<index;i++){
            newArr[i]=temp[i];
        }

        return  newArr;
    }


    public static  void printArr(int[] arr){
        for(int num:arr){
            System.out.println(num);
        }
    }
}
