
import java.util.*;
public class Student{
	//instance variables
	int id;
	String name;
   Student(int id, String name){
	  this.id =id;
	  this.name=name;
   }   
   public String toString() {
	   return "Id: " + id +" "+"Name: "+name;
   }
   @Override
   public int hashCode() {
	   return Objects.hash(id,name);
   }
   @Override
   public boolean equals(Object obj) {

       Student other = (Student) obj;

       return id == other.id &&
              name.equals(other.name);
   }
   public static void main(String[] args) {
	   System.out.println("How the hashCode() and equals() are helped to maintains the objects be unique");
	   Set<Student> s = new HashSet<>();
	   s.add(new Student(1,"Hari"));
	   s.add(new Student(2,"Ravi"));
	   s.add(new Student(1,"Hari"));
	   System.out.println(s);
   }
	

}