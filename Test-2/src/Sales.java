import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class Sales {
    public static void main(String[] args) {


     try(BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\Ford\\Desktop\\Test_MVI\\Test-2\\src\\Sales.txt"))) {
         String line;
         int totalMusic=0;
         int totalElectronics=0;
         int totalMobile=0;

         while((line= br.readLine())!=null){
             line=line.trim();

             if(line.isEmpty()) continue;

             String[] products=line.split(",");

              String category=products[2].trim();
              double cost=Double.parseDouble(products[3].trim());

              if(category.equalsIgnoreCase("Music")){
                  totalMusic+=cost;
              }
             else if(category.equalsIgnoreCase("Electronics")){
                  totalElectronics+=cost;
              }
              else if(category.equalsIgnoreCase("Mobile")){
                  totalMobile+=cost;
              }

         }
         try(BufferedWriter bw=new BufferedWriter(new FileWriter("Summary.txt"))){

             bw.write("itemCategory"+" "+"totalCost");
             bw.newLine();
             bw.write("Music "+totalMusic++);
             bw.newLine();
             bw.write( "Electronics "+totalElectronics);
             bw.newLine();
             bw.write("Mobile "+totalMobile);
             bw.newLine();

         } catch (Exception e) {
             e.printStackTrace();
         }
     }catch(Exception e){
         e.printStackTrace();
     }

    }
}
