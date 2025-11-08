import java.io.IOException;
public class week122 {
    static void func3() throws IOException {
        throw new IOException("Error occurred in func3()");
    }
    static void func2() throws IOException {
        func3();  
    }
    static void func1() {
        try {
            func2();  
        } catch (IOException e) {
            System.out.println("Exception handled in func1: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        System.out.println("Program started");
        func1();
        System.out.println("Program ended");
    }
}


