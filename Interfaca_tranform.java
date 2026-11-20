interface Transportable{
    void start();
    void stop();
}
class car implements Transportable{
    @Override 
    public void start(){
        System.out.println("meri rani tak tak tak");
    }
    @Override
    public void stop(){
        System.out.println("ruk ja meri jaan");
    }
}
class bicycle implements Transportable{
     @Override 
    public void start(){
        System.out.println("chal ja cycle");
    }
    @Override
    public void stop(){
        System.out.println("ruk ja cycle");
    }
}

public class Interfaca_tranform {
    public static void main(String[] args) {
     car c = new car();
    c.start();
    c.stop();

    bicycle b = new bicycle();
    b.start();
    b.stop();
    }
   
}
