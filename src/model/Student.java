package model;

public class Student {
    // different fields
    private String id;
    private String Name;
    private double marks;
    private int age;
    private String course;

    //constructor
    public  Student(String id, String Name, int age, double marks, String course){
        this.id = id;
        this.Name = Name;
        this. age = age;
        this.course=course;
        this.marks = marks;

    }
    //getters and setters (encapsulation)
     public String getID() {
        return id;
     }
     public void setID(String id){
        this.id=id;
     }

     public String getNAME(){
        return Name;
     }
     public void setNAME(String Name){
        this.Name=Name;
     }
     public String getCOURSE() {
        return course;
     }
     public void setCOURSE(String course){
        this.course=course;
     }

     public int getAGE(){
         return age;
     }
     public void setAGE(int age){
        this.age=age;
     }

     public double getMARKS(){
        return marks;
     }
     public void setMARKS(double marks){
        this.marks=marks;
     }

     @Override //annotations
    public String toString(){
        return "Student  {" + "ID= " + id + "Name = " + Name + " Age =" + age + "Course = " + course + "marks = " +marks + '}';
     }




}
