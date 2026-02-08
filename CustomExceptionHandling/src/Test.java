class InvalidAgeException extends Exception{
    InvalidAgeException(String msg){
        super(msg);
    }
}

class Voter{
    String name;
    int age;
    Voter(){

    }
    Voter(String name,int age) throws InvalidAgeException{
        if(age<18){
            throw  new InvalidAgeException("age Should be greater than 18");
        }else{
            this.name=name;
            this.age=age;
        }
    }


}

public class Test {

    public static void checkAge(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Invalid Age");
        }else{
            System.out.println("Voter is Eligible to Vote");
        }
    }
    public static void main(String[] args) {

       try{
           Voter v=new Voter("Amar",1);
           checkAge(19);
       }catch (InvalidAgeException e){
           e.printStackTrace();
       }
    }
}
