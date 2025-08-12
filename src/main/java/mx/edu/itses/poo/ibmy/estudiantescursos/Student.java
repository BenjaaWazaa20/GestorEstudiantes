package mx.edu.itses.poo.ibmy.estudiantescursos;
public class Student {
    private String name;
    private String tuition;
    private double average;
    public Student(String name){
        this.name=name;
    }
    public Student(String name,String tuition){
        this.name=name;
        this.tuition=tuition;
    }
    public Student(String name,String tuition,double average){
        this.name=name;
        this.tuition=tuition;
        this.average=average;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTuition() {
        return tuition;
    }

    public void setTuition(String tuition) {
        this.tuition = tuition;
    }

    public double getAverage() {
        return average;
    }

    public void setAverage(double average) {
        this.average = average;
    }
    
}
