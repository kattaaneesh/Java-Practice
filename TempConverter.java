import java.util.Scanner;

public class TempConverter{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter Celcius Temp: ");
int Celcius=sc.nextInt();
int Faren=((9*Celcius)/5)+32;
System.out.println("Faren: "+Faren);
sc.close();
}}
