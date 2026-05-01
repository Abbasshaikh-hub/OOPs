package Abbas.com.polymorphism;

public class Numbers {
    double sum (double a, int b){
        return a + b;
    }
    double sum (int a, int b){
        return a + b;
    }
    int sum (int a, int b, int c) {
        return a + b + c;
    }

    static void main() {
        Numbers obj = new Numbers();
        obj.sum(2,4);
        obj.sum(1,5,8);

//        obj.sum(7,8,9,15);


    }
}
