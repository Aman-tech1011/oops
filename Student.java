// Create a Student class with:
//- Roll number
//- Name
//- Marks
//Create 3 student objects and display their details using a method.
class Student{
    String StuName;
    int rollNo;
    int marks;

    Student(String StuName,int rollNo,int marks){
        this.StuName=StuName;
        this.rollNo=rollNo;
        this.marks=marks;
    }

    void printDetails(){
        System.out.println(StuName);
        System.out.println(rollNo);
        System.out.println(marks);
    }
   public static void main(String[] args){
    Student s1=new Student("Aman kumar", 01, 89);
    s1.printDetails();
}
}
