package club.model;

public class PremiumMembership extends Membership {
    
    protected final int price = 2500;
    PremiumMembership(String name , int month){
        this.name = name;
        this.month = month;
    }

    public void checkMonth() throws InvalidDurationException{
        try
        {
            if(month>=1 && month<=12){
                fix++;
                System.err.println("FC00"+fix);
            }
        }
        catch(InvalidDurationException e){
            System.err.println(e);
        }
    }

    @Override 
    public void type(){
        System.out.println("Premium MemberShip");
    }

    @Override 
    public void monthlyFee(){
        System.out.println("Fees:"+ price + "name");
    }

    @Override 
    public void totalFee(){
        if(month>=6){
           int res = month*2500;
           int mod = res%10;
           int finres = res - mod;

           System.out.println(finres);
        }
        else{
            int normal = month*2500;
            System.out.println(normal);
        }
    }
    @Override 
    public void receipt(){

    }
    @Override
    public void getCreated(){

    } 
}
