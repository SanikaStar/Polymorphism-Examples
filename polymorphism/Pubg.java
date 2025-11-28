package polymorphism;

public class Pubg {
	int bullets=30;
	
	public void turnRight()
	{
		System.out.println("turned right");
	}
	public void turnLeft()
	{
		System.out.println("turn right");
	}
	public void Fire()
	{
		if(bullets>0)
		{
			bullets--;
		System.out.println("Fired");
		System.out.println(bullets+" Lefted");
       
		}
		else {
         System.out.println("Reloaded");
		}
	}
	
	public void reload()
	{
		bullets=30;
	}
	
	public void forward(int steps)
	{
		System.out.println("went "+steps+" forward");
	}
	public void backward(int steps)
	{
		System.out.println("went "+steps+"forward");
	}

}
