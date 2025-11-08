package weekproject12;
class InvalidAgeException extends Exception {
    String msg;
    InvalidAgeException(String m){ msg = m; }
    public String getMessage(){ return msg; }
}
public class week124 {
    public static void main(String[] args) {
        try {
            int age = 15;
            if(age < 18) throw new InvalidAgeException("Invalid Age!");
            System.out.println("Valid Age");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
