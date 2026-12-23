package functioninterface;
import java.util.function.Consumer;
public class Funtion_Consumer {
	public static void main(String[] args) {
		Consumer<String> s= name -> System.out.println("Student " + name);
				s.accept("Saraswathi");
	}
	

}
