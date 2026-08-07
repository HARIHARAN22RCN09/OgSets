import java.util.*;

public class Test23{
	
 public static void main(){
	 HashSet<Employee> hs = new HashSet<>();
	 hs.add(new Employee(1,"Hari"));
	 hs.add(new Employee(1,"Hari") );
	 hs.add(new Employee(2,"Ravi"));
	 System.out.println(hs);
 }
}
 class Employee{
	int id;
	String name;
    Employee(int id, String name){
	  this.id =id;
	  this.name=name;
	}
	
	public  String toString(){
		return "Id: "+id+"Name: "+name;
	}
	public boolean equals(Object o){
		if(o == this){
			return true;
		}
		if(o==null||this.getClass()!=o.getClass()	){
			return false;
		}
		Employee emp = (Employee) o;
		return id==emp.id&&Objects.equals(name,emp.name);
	}

     public int hashCode(){
	  return Objects.hash(id,name);
	 }
}