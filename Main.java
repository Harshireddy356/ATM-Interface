import java.util.*;
public class Main{
    public static void main(String[] args)
    {
        AtmInterfaceImplementation obj =new AtmInterfaceImplementation();
        int AccountNumber=11223344;
        int pass=1703;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Your Account NUmber:");
        int AccNum=sc.nextInt();
        System.out.println("Enter your password:");
        int pin=sc.nextInt();
        if((AccNum==AccountNumber) && (pin==pass))
        {
           System.out.println("Welcome to ATM!!");
           while(true)
           {
            System.out.println(" 1.view Balance\n 2.deposit\n 3.withdraw\n 4.view Ministatement\n 5.exit");
            System.out.println("Enter your Choice:");
            int ch=sc.nextInt();
             if(ch==1)
               { 
                   obj.viewBalance();
               }
             else if(ch==2)
                {
                   System.out.println("Enter the amount to deposit:");
                   double depositAmount=sc.nextDouble();
                   obj.deposit(depositAmount);
                }
             else if(ch==3)
               {
                  System.out.println("Enter the amount to withdraw:");
                  double withdrawAmount=sc.nextDouble();
                  obj.withdraw(withdrawAmount);
               }
             else if(ch==4)
              {
                  obj.ministmnt();
              }
             else if(ch==5)
             {
                  System.out.println("Thankyou for using ATM..Visit again");
                  System.exit(0);
             }
             else
             {
                System.out.println("Enter correct choice to continue..");
             }
           }
        }
    else{
            System.out.println("Invalid Credentials");
        }
        
    }
}
