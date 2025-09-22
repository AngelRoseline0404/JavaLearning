package Learning;
class MutableString{
	public static void StringBufferMutable() {
		StringBuffer sb = new StringBuffer("Angel");
		sb.append("Roseline");
		
		System.out.println(sb);
		String str= sb.toString();
		
		System.out.println(str);
	}
	public static void StringBuilderMutable() {
		StringBuilder sb = new StringBuilder("Angel");
		sb.append("Roseline");
		
		System.out.println(sb);
		String str= sb.toString();
		
		System.out.println(str);
	}
}
public class TypeOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String firstName = "Angel";
		String lastName = new String ("Roseline");
		
		System.out.println(firstName.concat(lastName));
		System.out.println(firstName + " " + lastName);
		
		MutableString.StringBufferMutable();
		MutableString.StringBuilderMutable();
	}
}
