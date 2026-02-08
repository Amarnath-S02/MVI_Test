public abstract  class Vehicle {
    String name;
    int model;
    Vehicle(String name,int model){
        this.name=name;
        this.model=model;
    }
    public abstract void startEngine();
}

class Car extends  Vehicle{

    Car(String name,int model){
        super(name,model);
    }

    @Override
    public void startEngine() {
        System.out.println(name+" Car and Model number "+model+" is Started");
    }
}

class TestingVehicles{
    public static void main(String[] args) {
        Vehicle car=new Car("Audi",2024);

        car.startEngine();
    }
}