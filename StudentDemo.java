import java.util.Scanner;
class Student1
{
String usn, name, branch, phone;
void read()
{
Scanner sc = new Scanner(System.in);
System.out.print("Enter USN:");
usn = sc.nextLine();
System.out.print("enter name:");
name = sc.nextLine();
System.out.print("enter branch:");
branch = sc.nextLine();
System.out.print("enter phone:");
phone = sc.nextLine();
}
}
void display()
{
System.out.print(usn+"\t"+name+"\t"+branch+"\t"+phone);
}
public class StudentDemo1
{
public static void main(String[]args)
{
Scanner sc = new Scanner(System.in);
System.out.print("enter number of students:");
int n = sc.nextInt();
Student1 s[] = new Student1[n];
for(int i=0; i<n; i++);
{
s[i]=new Student1();
System.out.print("\n enter details of students"+(i+1));
s[i].read();
}
System.out.print("\nUSN\tName\tBranch\tPhone");
System.out.print("=====================================");
for (int i=0; i<n; i++);
{
s[i].display();
}
}
}