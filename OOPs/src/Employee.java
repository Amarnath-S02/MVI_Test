public class Employee {

    int id;
    String name;
    double salary;

   Employee(int id,String name,double salary ){
       this.id=id;
       this.name=name;
       this.salary=salary;
   }

    public double calculateSalary(){
        return  salary;
    }
}

class Manager extends Employee {
    private double bonus;

    Manager(int id, String name, double salary, double bonus) {
        super(id, name, salary);
        this.salary = salary;
    }

    public void bonus(double bonus) {
        this.salary += bonus;
    }

    @Override
    public double calculateSalary() {
        return  salary+bonus;
    }
}

class Test{
    public static void main(String[] args) {
        Employee e1=new Manager(1,"Amar",40000,4000);

        System.out.println("Total salary: "+e1.calculateSalary());
    }
}
