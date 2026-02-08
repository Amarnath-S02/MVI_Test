import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.*;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;

public class Student{
    private int stud_id;
    private String name;
    private int age;
    private String gmail;
    private String department;

    public int getStud_id() {
        return stud_id;
    }
    public void setStud_id(int stud_id) {
        this.stud_id = stud_id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public String getGmail() {
        return gmail;
    }
    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }



    public static void main(String[] args) {
        final String username="root";
        final String password="Kaleeswari@2002";
        final String url="jdbc:mysql://localhost:3306/StudentManagementSystem";
        Scanner sc=new Scanner(System.in);
        LinkedList<Student> list = new LinkedList<>();;


       try(Connection con=DriverManager.getConnection(url,username,password)){
           con.setAutoCommit(false);

        while(true){
            System.out.println();
            System.out.println("1. Insert Student to Student.txt File then Read From this File Added to DB");
            System.out.println("2. Update Student Name");
            System.out.println("3. Delete Student by Age");
            System.out.println("4. View All Students");
            System.out.println("5. Exit");
            System.out.println("Enter the Options:");

            int choice=sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.print("Enter number of students: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < n; i++) {
                        Student st = new Student();

                        System.out.print("Id: ");
                        st.setStud_id(sc.nextInt());
                        sc.nextLine();

                        System.out.print("Name: ");
                        st.setName(sc.nextLine());

                        System.out.print("Age: ");
                        st.setAge(sc.nextInt());
                        sc.nextLine();

                        System.out.print("Email: ");
                        st.setGmail(sc.nextLine());

                        System.out.print("Department: ");
                        st.setDepartment(sc.nextLine());

                        list.add(st);
                    }

                    try(BufferedWriter br=new BufferedWriter(new FileWriter("C:\\Users\\Ford\\Desktop\\Test_MVI\\JDBC\\src\\Student.txt"))){

                        ListIterator<Student> it= list.listIterator();

                        while (it.hasNext()){
                            Student st= it.next();
                            br.write(
                                    st.getStud_id()+","+st.getName()+","+st.getAge()+","+
                                            st.getGmail()+","+st.getDepartment()
                            );
                            br.newLine();
                        }

                        list.clear();
                        System.out.println("Student.txt file Succesfully Created With Data");
                    }

                    try(BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\Ford\\Desktop\\Test_MVI\\JDBC\\src\\Student.txt"));
                        PreparedStatement ps=con.prepareStatement("insert into Student values(?,?,?,?,?);")){
                        String line;
                        while((line=br.readLine())!=null) {
                            line = line.trim();
                            if (line.isEmpty()) continue;

                            String[] students = line.split(",");

                            int stud_id = Integer.parseInt(students[0].trim());
                            String name = students[1].trim();
                            int age = Integer.parseInt(students[2].trim());
                            String gmail = students[3].trim();
                            String department = students[4].trim();

                            Student st = new Student();
                            st.setStud_id(stud_id);
                            st.setName(name);
                            st.setAge(age);
                            st.setGmail(gmail);
                            st.setDepartment(department);


                            ps.setInt(1, st.getStud_id());
                            ps.setString(2, st.getName());
                            ps.setInt(3, st.getAge());
                            ps.setString(4, st.getGmail());
                            ps.setString(5, st.getDepartment());
                            ps.addBatch();
                        }
                         int[] res=ps.executeBatch();
                           if(res.length>0){
                               System.out.println("Data inserted Sucessfully..!");
                           }
                    }
                    con.commit();

                break;


                case 2:
                    try(PreparedStatement up=con.prepareStatement("update Student set name=? where id=?;")){
                        System.out.println("Enter a new name you want to update:");
                        String name=sc.nextLine();
                        up.setString(1,name);

                        System.out.println("Enter the id of Student you want to update:");
                        int age=sc.nextInt();
                        sc.nextLine();
                        up.setInt(2,age);

                       up.executeUpdate();
                        System.out.println("Updated SucessFully");
                    }
                    con.commit();
                    break;

                case 3:
                    try(PreparedStatement ps=con.prepareStatement("delete from student where age=?;")){
                        System.out.println("Enter Student Age:");
                        int age=sc.nextInt();
                        sc.nextLine();
                        ps.setInt(1,age);
                        int row=ps.executeUpdate();
                        if(row>0){
                            System.out.println("Student Record Deleted SucessFully");
                        }

                    }
                    con.commit();
                  break;

                case 4:
                    try(Statement st=con.createStatement()){
                        String sql="Select * from Student;";

                        ResultSet rs= st.executeQuery(sql);
                        System.out.println("id  name age email department");
                        while(rs.next()){
                            System.out.println(
                                    rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+
                                    rs.getString(4)+" "+rs.getString(5)
                            );
                        }
                    }
                    break;

                case 5:
                    System.out.println("Program Exited");
                    return;

                default:
                      System.out.println("Invalid Choice");
            }
        }
       }catch(Exception e){
           e.printStackTrace();
       }
    }
}
