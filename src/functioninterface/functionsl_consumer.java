package functioninterface;

import java.util.function.Consumer;

public class functionsl_consumer {

    public static void main(String[] args) {

        Consumer<String> s = name -> System.out.println("name " + name);
        s.accept("XYZ");

        Consumer<Integer> m = marks -> System.out.println("marks " + marks);
        m.accept(85);
    }
}