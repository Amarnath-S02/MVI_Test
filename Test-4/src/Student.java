import java.io.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class Student {
    private String stud_id;
    private  String stud_name;
    private int marks;

    public void setStud_id(String stud_id) {
        this.stud_id = stud_id;
    }
    public String getStud_id() {
        return stud_id;
    }

    public void setStud_name(String stud_name) {
        this.stud_name = stud_name;
    }

    public String getStud_name() {
        return stud_name;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }


    @Override
    public String toString(){
        return (stud_id+" "+stud_name+" "+" "+marks);
    }

    public static void main(String[] args) {
        LinkedHashMap<String,Student> map=new LinkedHashMap<>();
        try(BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\Ford\\Desktop\\Test_MVI\\Test-4\\src\\Student.txt"))){

            br.readLine();
            String line;
            while((line=br.readLine())!=null){
                line=line.trim();

                String[] students=line.split("\\s+");
                String id=students[0].trim();

                int mark=Integer.parseInt(students[3].trim());

                if(!map.containsKey(id)){
                    Student st=new Student();
                    String name=students[1].trim();

                    st.setStud_id(id);
                    st.setStud_name(name);
                    st.setMarks(mark);

                    map.put(id,st);
                }else{
                    Student s=map.get(id);
                    s.setMarks(s.getMarks()+mark);
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        try(BufferedWriter bw=new BufferedWriter(new FileWriter("C:\\Users\\Ford\\Desktop\\Test_MVI\\Test-4\\src\\Student_Summary.txt"))){
            bw.write("StudentId  Name   TotalMarks");
            bw.newLine();
            Iterator<Map.Entry<String,Student>> it=map.entrySet().iterator();
            while(it.hasNext()){
                Map.Entry<String,Student> entry=it.next();
                bw.write(
                        entry.getKey()+" "+entry.getValue().getStud_name()+" "+entry.getValue().getMarks()
                );
                bw.newLine();
            }
            System.out.println("Student_Summary file Sucessfully Created");
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
