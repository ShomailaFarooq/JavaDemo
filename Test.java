package Interfaces;
//child
class Test extends ToBeExtended implements B,C 
{
	public void name()
	{
		System.out.println("Vani");
	}
	public void university()
	{
		System.out.println("Banasthali");
	}
	public void yearOfPassing()
	{
		System.out.println("2021");
	}
	public static void main(String[] args) 
	{
		B ob1=new Test();
		ob1.university();
		ob1.name();
		Test obj=new Test();
		obj.yearOfPassing();
		obj.displayMessage();
		
	}
}
