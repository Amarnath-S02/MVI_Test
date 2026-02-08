import java.io.*;

public class Sales {
    public static void main(String[] args) {
        int totalMusic=0;
        int totalElec=0;
        int totalMobile=0;
        try{
            File f=new File("Sale_Summary.txt");
            f.createNewFile();

            try (BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\Ford\\Desktop\\Test_MVI\\Test-3\\src\\Sales.txt"))){
                String line;
                while((line=br.readLine())!=null){
                    line=line.trim();

                    if(line.isEmpty()) continue;

                    String[] items=line.split(",");

                    String category=items[2].trim();
                    int cost=Integer.parseInt(items[3].trim());

                    if(category.equalsIgnoreCase("Music")){
                        totalMusic+=cost;
                    }
                    else if(category.equalsIgnoreCase("Electronics")){
                        totalElec+=cost;
                    }else{
                        totalMobile+=cost;
                    }
                }

            }catch (IOException e){
                e.printStackTrace();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        try(BufferedWriter bw=new BufferedWriter(new FileWriter("C:\\Users\\Ford\\Desktop\\Test_MVI\\Test-3\\src\\Sale_Summary.txt"))){
            bw.write("ItemCategory ,  totalsCost");
            bw.newLine();
            bw.write("Music ,"+totalMusic);
            bw.newLine();
            bw.write("Electronis ,"+totalElec);
            bw.newLine();
            bw.write("Mobile ,"+totalMobile);

            System.out.println("Sales_summary.txt file sucessfully created");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
