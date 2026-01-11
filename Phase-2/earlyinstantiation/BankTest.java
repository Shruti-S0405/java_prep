import earlyinstantiation.PhonePe;
import earlyinstantiation.BankAccount;
import java.util.*;
import java.io.*;
public class BankTest{
    public static void main(String args[]){
        PhonePe p = new PhonePe("123", 638258060);
        BankAccount b1 = new BankAccount(4521401);
        System.out.println(p.upiId);
    }
}