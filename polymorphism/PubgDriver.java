package polymorphism;

public class PubgDriver {
	public static void main(String[] args) {
		Pubg p1=new PubgV2();
		p1.Fire();
		p1.backward(30);
		p1.forward(10);
		p1.turnLeft();
		p1.turnRight();
	}

}
