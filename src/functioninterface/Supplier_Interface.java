package functioninterface;
import java.util.function.Supplier;
import java.util.Random;
public class Supplier_Interface {
	public static void main(String[] args) {
		Supplier<Integer> random = () ->100+new Random().nextInt(10000);
		System.out.println(random.get());
	}

}
