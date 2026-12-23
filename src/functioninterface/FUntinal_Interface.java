package functioninterface;
import java.util.function.Function;
public class FUntinal_Interface {
	public static void main(String[] args) {
		Function<Integer, Integer> s= n -> n*n;
		System.out.println(s.apply(5));
		System.out.println(s.apply(10));
	}
	

}
