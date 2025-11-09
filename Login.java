import java.util.Scanner;
public class Login{
public static void main(String[]args){
Scanner input = new Scanner(System.in);

String correctUsername = "edmond";
int correctPin = 123456;

System.out.print("Enter username: ");
String username = input.nextLine();

System.out.print("Enter pincode: ");
int pin = input.nextInt();

if (username.equals(correctUsername) && pin == correctPin) {
System.out.println("Login Sucessful");
}
else {
System.out.println("Login Failed");
}
}
}
