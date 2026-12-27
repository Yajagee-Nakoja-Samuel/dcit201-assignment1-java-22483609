// YajageeNakoja Samuel-22483609- question.1
public class MoMoWallet{
  private String ownerName;
  private final String phoneNumber;
  private String pin;
  private double balance;
  private double withdrawnToday;
  private int transactionCount;
  public static final double DAILY_LIMIT=5000.0;

  // constructor
 public MoMoWallet(String ownerName, String phoneNumber, String pin){
  if(!phoneNumber.matches("0\\d{9}")){
    throw new IllegalArgumentException("Invalid phone number");
    
  }
  if(!pin.matches("\\d{4}")){throw new IllegalArgumentException("pin must be 4 digits ");}
  this.ownerName=ownerName;
  this.phoneNumber=phoneNumber;
  this.pin=pin;
  this.balance=0;


 }
 public boolean deposit(double amount){
  if(amount<=0){
    return false;
  }
  balance=balance+amount;
  transactionCount++;
  return true;
 }
 public double getBalance(){
  return balance;
 }
 
}