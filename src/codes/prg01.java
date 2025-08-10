package codes;

public class prg01 {
	
	public void onetoten()
	{
		for(int i=0;i<=10;i++)
		{
			System.out.println(i);
		}
	
	}
	
	public void twototwenty()
	{
		for(int i=2;i<=20;i++)
		{
			System.out.println(i);
		}
	
	}
	
	public void multipleof5()
	{
		for(int i=2;i<=20;i++)
		{
			if(i%2==0)
			{
				System.out.println(i);
			}
		}
	
	}
	
	public void reversetentoone()
	{
		for(int i=10;i>=1;i--)
		{
			
			System.out.println(i);
		}
	
	}
	
	
	public void onetofive()
	{
		for(int i=1;i<=5;i++)
		{
			int j=i*i;
			System.out.println(j);
		}
	
	}
	
	
	

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		 prg01 a=new prg01();
		 a.onetofive();
		 
		 
 
	}

}
