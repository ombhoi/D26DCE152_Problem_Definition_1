package club.model;

abstract class Membership {

    protected static  int fix=0;
    protected static int id;
    protected static String name;
    protected int month;
 
    abstract public void type();
    abstract protected void monthlyFee();
    abstract public void totalFee();
    abstract public void receipt();
    abstract public void getCreated();
    
}