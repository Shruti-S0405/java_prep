package lazyinstantiation;
public class Phone {
    SimCard sim;

    public void insertSim(){
        sim = new SimCard();
    }

    //main method for exe
    public static void main(String[] args){
        Phone p1 = new Phone();
        System.out.println(p1);
    }
}
