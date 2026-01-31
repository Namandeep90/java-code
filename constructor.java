class Student{
    int id;
    String name;
    int age;
	 Student(){
	this(20, "Namandeep", 21);
        
	System.out.println("Inside 0 args constructor");
    }
    Student(int i){
        id=i;
        name="NULL";
        age=0;
    }
    Student(int i,String n) {
        this(20);
System.out.println("Inside 2 args constructor");
    }
    Student(int i,String n,int a) {
        
System.out.println("Inside 3 args constructor");

    }

    void display() {
        System.out.println("ID:"+id+", Name: "+name +", Age: "+age);
    }
    public static void main(String[] args){
        Student s1=new Student();                
    
    }
}