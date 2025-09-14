import java.util.HashMap;
import java.util.Map;
public class AtmInterfaceImplementation implements AtmInterface {
    Map<Double,String> ministatement=new HashMap<>();
    ATM ob=new ATM();
    public void viewBalance()
    {
        System.out.println("The balance fetched from your account is"+" "+ob.getBalance());
    }
    public void deposit(double depositAmount)
    {
        System.out.println(depositAmount+" "+"has deposited in your Account");
        ministatement.put(depositAmount," deposited Successfully.");
        ob.setBalance(ob.getBalance()+depositAmount);
        viewBalance();
    }
    public void withdraw(double withdrawAmount)
    {
        if(withdrawAmount<=ob.getBalance() && withdrawAmount%500==0)
        {
           System.out.println(withdrawAmount+" "+"has withdrawed from your Account");
           ministatement.put(withdrawAmount,"withdrawed.");
           ob.setBalance(ob.getBalance()-withdrawAmount);
           viewBalance();
        }
        else{
    System.out.println("insuffcient balance or user cant withdraw money as your wish it should be in the formatt of 500s or 1000's");
        }
    
    }
    public void ministmnt()
    {
        for(Map.Entry<Double,String> m: ministatement.entrySet())
        {
            System.out.println(m.getKey()+""+m.getValue());
        }
    }
    
}
