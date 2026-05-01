package Abbas.com.polymorphism;

public class Main {
  public static void main() {
//      How OVERRIDING happens

     /* Parent obj = new child();
      Here, which method will be called depend on the child type: ' new child();'
      This is known as Upcasting*/
        Shapes shape = new Shapes();
        Shapes circle = new Circle();
        Shapes square = new Square();

        circle.area();

        // how java determine this?
//      Dynamic Method Dispatch
    }
}
