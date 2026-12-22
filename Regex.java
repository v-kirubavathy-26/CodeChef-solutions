import java.util.regex.*;
public class Regex {
	public static void main(String[] args) {
		Pattern p=Pattern.compile("[a-zA-Z]");
		Matcher m=p.matcher("text123TEXT");
		while(m.find()) {
			System.out.print(m.group());
		}
	}
	

}
