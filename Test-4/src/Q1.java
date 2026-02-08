import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        HashMap<String,Double> map=new HashMap<>();

        for(int i=0;i<5;i++){
            System.out.println("Enter a key:(String)");
            String key=sc.nextLine();

            System.out.println("Enter a Value:(Double)");
            double value=sc.nextDouble();
            sc.nextLine();

            map.put(key,value);
        }

        try(BufferedWriter bw=new BufferedWriter(new FileWriter("Data.txt"))){
            Iterator<Map.Entry<String,Double>> it=map.entrySet().iterator();
            while(it.hasNext()){
                Map.Entry<String,Double> entry=it.next();
                bw.write("Key , Value");
                bw.newLine();

                bw.write(
                        entry.getKey()+" ,  "+entry.getValue()
                );
                bw.newLine();
            }

            System.out.println("Data Sucessfully writted into a file");
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
