public class ATM {
    private double Balance;
    private double depositAmount;
    private double withdrawAmount;
    public ATM(){
        //default Constructor
    }
    // we will use getters and setters
    public double getBalance()
    {
        return Balance;
    }
    public void setBalance(double Balance)
    {
        this.Balance=Balance;
    }
    public double getdepositAmount()
    {
        return depositAmount;
    }
    public void setdepositAmount(double depositAmount)
    {
        this.depositAmount=depositAmount;
    }
    public double getwithdrawAmount()
    {
        return withdrawAmount;
    }
    public void setwithdrawAmount(double withdrawAmount)
    {
        this.withdrawAmount=withdrawAmount;
    }


}
