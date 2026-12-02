package club.model;

public class BasicMembership extends Membership{

    protected final int price = 1000;
    BasicMembership(String name , int month){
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
        System.out.println("Public MemberShip");
    }

    @Override 
    public void monthlyFee(){
        System.out.println("Fees:"+ price + "name");
    }

    @Override 
    public void totalFee(){
        int res = month*price;
        System.out.println(res);

    }
    @Override 
    public void receipt(){
        
    }
    @Override
    public void getCreated(){

    } 

}
