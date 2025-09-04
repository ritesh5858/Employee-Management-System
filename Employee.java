
import java.util.Random;

public class Employee {
	
		    private int id;
		    private String name;
		    private String department;
		    private double salary;

		    /*
		     * While the constructor is used to initialize the object, getters and setters are
		     *  used to access and modify the private fields of the object after it has been created. 
		     *  They allow controlled access to the private data members.
		     */
		    public Employee(int id, String name, String department, double salary) {
		        this.id = id;
		        this.name = name;
		        this.department = department;
		        this.salary = salary;
		    }

		    // Getter and Setter Methods
		    public int getId() {
		        return id;
		    }

		    public void setId(int id) {
		        this.id = id;
		    }

		    public String getName() {
		        return name;
		    }

		    public void setName(String name) {
		        this.name = name;
		    }

		    public String getDepartment() {
		        return department;
		    }

		    public void setDepartment(String department) {
		        this.department = department;
		    }

		    public double getSalary() {
		        return salary;
		    }

		    public void setSalary(double salary) {
		        this.salary = salary;
		    }
		    @Override
		    public String toString() {
		    	return "ID: "+id+",Name:" +name+ ",Department:"+department+",Salary:"+salary;
		    }}
/*
		    @Override
		    public String toString() {
		        return "ID: " + id + ", Name: " + name + ", Department: " + department + ", Salary: " +salary;	    
		    

	}

}
*/