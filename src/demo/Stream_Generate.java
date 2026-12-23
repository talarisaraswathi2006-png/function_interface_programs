package demo;
import java.util.stream.*;
public class Stream_Generate {
	public static void main(String [] args) {
		Stream.generate(()->"I WANT TO LEARN JAVA FULL STACK I WILL LEARN JAVA AND I EXPLORE NEW THINGS IN JAVA")
		.limit(5)
		.forEach(System.out::println);
	
}
}
