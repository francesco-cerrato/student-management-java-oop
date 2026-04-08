//Student class that extends Person (inheritance)
public class Student extends Person 
{
	private double grade;

	//Constructor
    public Student(String name, int age, double grade) 
    {
    	//The term "super" calls the parent constructor with parameters
        super(name, age);
        this.grade = grade;
    }

    //Override method (polymorphism)
    @Override
    public void printInfo() 
    {
        System.out.println("Student: " + name + ", Age: " + age + ", Grade: " + grade);
    }

    //Getter for grade
    public double getGrade() 
    {
        return grade;
    }
}