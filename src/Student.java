import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Student {
    private String stud_id;
    private String name;
    private String subjects;
    private int marks;

    public void setStud_id(String stud_id) {
        this.stud_id = stud_id;
    }

    public String getStud_id() {
        return stud_id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    public void setSubjects(String subjects) {
        this.subjects = subjects;
    }

    public String getSubjects() {
        return subjects;
    }

    @Override
    public String toString(){
        return (stud_id+" "+name+" "+subjects+" "+marks);
    }

    public static void main(String[] args) {
        HashMap<String,Student> map=new HashMap<>();
        try(BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\Ford\\Desktop\\Test_MVI\\src\\Student.txt"))){

            String line;
            br.readLine();
            while((line=br.readLine())!=null){
                line=line.trim();

                String[] words=line.split("\\s+");

                  String id =words[0].trim();
                  String name=words[1].trim();
                  String subjects=words[2].trim();
                 int  mark=Integer.parseInt(words[3].trim());



                  if(map.containsKey(id)){
                      Student s = map.get(id);
                      s.setMarks(s.getMarks() + mark);

                  }else{

                      Student s = new Student();
                      s.setStud_id(id);
                      s.setName(name);
                      s.setMarks(mark);
                      map.put(id, s);
                  }
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        try(BufferedWriter bw=new BufferedWriter(new FileWriter("student_summary.txt"))){
            Iterator<Map.Entry<String,Student>> it=map.entrySet().iterator();
            while(it.hasNext()){
                Map.Entry<String,Student> entry=it.next();
                bw.write(
                        entry.getKey()+" "+entry.getValue().getName()+" "+entry.getValue().getMarks()
                );
                bw.newLine();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
