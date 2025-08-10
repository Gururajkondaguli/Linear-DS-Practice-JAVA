package codes;

public class dowhile {
	
	public void onetofive()
	{
		int i=0;
		do
		{
			 System.out.println(i);
		}
		while(i<=10);
	 
	}
	
	public void oddonetoten()
	{
		int i=0;
		do
		{
			if(i%2!=0)
			{
				System.out.println(i);
			}
			i++;
		}
		while(i<=10);
	 
	}
	
	public void multipleoftwo()
	{
		int i=0;
		do
		{
			if(i%2==0)
			{
				System.out.println(i);
			}
			i++;
		}
		while(i<=10);
	 
	}
	
	public void fivetoone()
	{
		int i=5;
		do
		{
			
			System.out.println(i);
			i--;
		}
		while(i>=1);
	 
	}
	
	public void sumoffivetoone()
	{
		int i=5;
		int sum=0;
		do
		{
			sum=sum+i;
			
			i--;
		}
		while(i>=1);
		System.out.println(sum);
	 
	}


	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		dowhile b=new dowhile();
		b.sumoffivetoone();
	 

	}

}
