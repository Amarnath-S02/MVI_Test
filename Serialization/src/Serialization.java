
import java.io.*;

class Student implements  Serializable{
    String name;
    transient String password;

    Student(String name,String password){
        this.name=name;
        this.password=password;
    }
}
public class Serialization  {
    public static void main(String[] args) {

        Student s=new Student("Amar","1234");
        try{
            File f=new File("Amar.txt");
            f.createNewFile();
            FileOutputStream fs=new FileOutputStream(f);
            ObjectOutputStream os=new ObjectOutputStream(fs);
            os.writeObject(s);
            os.close();
        } catch (IOException e) {
            e.printStackTrace();
        }


        try{
            FileInputStream fs=new FileInputStream("Amar.txt");
            ObjectInputStream os=new ObjectInputStream(fs);

            Student s1=(Student) os.readObject();
            os.close();

            System.out.println("Username "+s1.name);
            System.out.println("Passsword: "+s1.password);
        }catch (ClassNotFoundException | IOException e){
            e.printStackTrace();
        }
    }
}
