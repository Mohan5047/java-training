
/*class BankAccount
{
	private int x;
	
	public void setData(int x)
	{
		if(x>=0) {
		this.x=x;
		}else {
			System.out.print("invalid input");
		}
	}
	public int getData() {

		return x;

	}

}
 public class encap
{
	public static void main(String[]args)
	{
		BankAccount ba=new BankAccount();
	ba.setData(100000);;
	System.out.println(ba.getData());
	}

}*/

                                                    // Encapsulation

/*class Customer
{
	private int cID;
	private String cName;
	private long cNum;


public void setData(int cID,String cName,long cNum)
{
	this.cID=cID;
	this.cName=cName;
	this.cNum=cNum;
}
public int getcID()
{
	return cID;
}
public String getcName()
{
	return cName;
}
public long getcNum()
{
	return cNum;
}
}
public class Demo
{
	public static void main(String[]args)
	{
		Customer c=new Customer();
		c.setData(1,"Rohit",97743699);
		System.out.println(c.getcID());
	System.out.println(c.getcName());
		System.out.print(c.getcNum());
	}
}*/

                                                    //    Constracter

/*class Customer
{
	private int cID;
	private String cName;
	private long cNum;


public Customer(int cID,String cName,long cNum)
{
	this.cID=cID;
	this.cName=cName;
	this.cNum=cNum;
}
public int getcID()
{
	return cID;
}
public String getcName()
{
	return cName;
}
public long getcNum()
{
	return cNum;
}
}
public class Demo
{
	public static void main(String[]args)
	{
		Customer c= new Customer(1,"Rohit",97743699);
	
		System.out.println(c.getcID());
	System.out.println(c.getcName());
		System.out.println(c.getcNum());
	}
}*/

                                                 //  constractor overloading

/*class Customer
{
	private int cID;
	private String cName;
	private long cNum;
	public Customer(){
		cID=1;
		cName="arul";
		cNum=98765;
	}


public Customer(int cID,String cName,long cNum)
{
	this.cID=cID;
	this.cName=cName;
	this.cNum=cNum;
}
public int getcID()
{
	return cID;
}
public String getcName()
{
	return cName;
}
public long getcNum()
{
	return cNum;
}
}
public class Demo
{
	public static void main(String[]args)
	{
		 
Customer c1= new Customer();

		System.out.println(c1.getcID());
	   System.out.println(c1.getcName());
		System.out.println(c1.getcNum());

		Customer c2= new Customer(1,"Rohit",97743699);
	
		System.out.println(c2.getcID());
	System.out.println(c2.getcName());
		System.out.println(c2.getcNum());
		
		 
		
	}
}*/
/*class Customer
{
	private int cID;
	private String cName;
	private long cNum;
	public Customer(){
		cID=1;
		cName="Arul";
		cNum=23456;
	}
	public Customer(int cID,String cName, long cNum)
	{
		this();
		this.cID =cID;
        this.cName=cName;
		this.cNum=cNum;
	}
	public int getcID()
	 {
		return cID;
	 }
	public String getcName(){
		return cName;
	}
	public long getcNum(){
		return cNum;
	}
}
class Demo{
	public static void main(String[]args){
	
		Customer c2= new Customer(1,"Rohit",97743699);
	
		System.out.println(c2.getcID());
	System.out.println(c2.getcName());
		System.out.println(c2.getcNum());

	}

}*/