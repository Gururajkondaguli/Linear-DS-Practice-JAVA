package codes;

public class while01 {
	public void onetofive()
	{
		 int i=0;
		while(i<=5)
		{
			System.out.println(i);
			i++;
		}
		
	
	}
	
	
	public void evennumber()
	{
		int i=0;
		while(i<=10)
		{
			if(i%2==0)
			{
				System.out.println(i);
				
			}
			i++;
		}
		
	
	}
	
	
	public void multipleofthree()
	{
		int i=0;
		while(i<=30)
		{
			if(i%3==0)
			{
				System.out.println(i);
				
			}
			i++;
		}
		
	
	}
	
	
	public void tentoone()
	{
		int i=10;
		while(i>=1)
		{
			 System.out.println(i);
			 i--;
		}
		
	
	}
	
	public void sumofonetoten()
	{
		 int i=0;
		 int sum=0;
		while(i<=10)
		{
			 sum=sum+i;
			 i++;
		}
		System.out.println(sum);
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		while01 b=new while01();
		 b.sumofonetoten();
		

	}

}
