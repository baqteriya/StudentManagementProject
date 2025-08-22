package Manager;

public class Student {
    private String name;
    private int rollno;
    private String course;
    private double marks;
    public Student(String name,int rollno,String course,double marks){
        this.name=name;
        this.rollno=rollno;
        this.course=course;
        this.marks=marks;

    }
    public String toString(){
        return "Name:"+name+",RollNo:"+rollno+",Course:"+course+",Marks:"+marks;


    }
}
