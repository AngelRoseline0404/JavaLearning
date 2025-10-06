package Learning;

enum RateScore{
	PartiallyMeets(2),MeetTheExpectation(3),Exceed(4),Outstanding(5);
	private int r;
	
	private RateScore() {
		setRate(1);
	}
	private RateScore(int r) {
		this.setRate(r);
	}
	public int getRate() {
		return r;
	}
	public void setRate(int r) {
		this.r = r;
	}
}

enum Rate{
	PartiallyMeets,MeetTheExpectation,Exceed,Outstanding;
}
class Condition{
	public int ifElseCondition(Rate r) {
		if (r == Rate.Outstanding) {
			return 5;
		}
		else if (r == Rate.Exceed) {
			return 4;
		}
		else if (r == Rate.MeetTheExpectation) {
			return 3;
		}
		else if (r == Rate.PartiallyMeets) {
			return 2;
		}
		else {
			return 0;
		}	
	}
	
	public int switchCondition(Rate r) {
		switch(r) {
			case Outstanding:
				return 5;
			case Exceed:
				return 4;
			case MeetTheExpectation:
				return 3;
			case PartiallyMeets:
				return 2;
			default :
				return 0;
		}
	}
}
public class Enum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Print the Rate Index
		for ( Rate r : Rate.values()) {
			System.out.println(r +" : "+ r.ordinal());
		}
		// Print the Rating Score
		for ( RateScore r : RateScore.values()) {
			System.out.println(r +" : "+ r.getRate());
		}
		
		Condition c = new Condition();
		System.out.println(c.ifElseCondition(Rate.Exceed));
		System.out.println(c.switchCondition(Rate.MeetTheExpectation));
		
	}

}
