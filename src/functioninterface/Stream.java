package functioninterface;
public class Stream {
	public static void main(String[] args) {
		java.util.stream.Stream<String> 
		s = java.util.stream.Stream.of("java", "react", "flutter");
		s.forEach(System.out::println);
	}

}
