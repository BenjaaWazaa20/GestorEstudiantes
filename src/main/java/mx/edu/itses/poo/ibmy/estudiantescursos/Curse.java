package mx.edu.itses.poo.ibmy.estudiantescursos;

import java.util.Random;

public class Curse {
    private Student Student;
    private Student Student2;
    private double GeneralAverage;
    public static int contstudent;
    public void lista(Student Student){
        System.out.println("Estudiante: "+Student.getName());
        System.out.println("Matricula: "+Student.getTuition());
        System.out.println("Promedio Personal: "+Student.getAverage());
        Random r = new Random();
        int numcurse=r.nextInt(1,3);
        switch (numcurse) {
            case 1:
                System.out.println("Curso: Matematicas");
                break;
            case 2:
                System.out.println("Curso: Ciencias");
                break;
            default:
                System.out.println("Curso: Ingles");
                break;
        }
        contstudent++;
    }
    public void Prom(Student Student,Student Student2){
        double prom=Student.getAverage()+Student2.getAverage();
        double GeneralAverage = prom/contstudent;
        this.GeneralAverage=GeneralAverage;
        System.out.println("Estudiantes inscritos: "+contstudent);
        System.out.println("El promedio General es: "+this.GeneralAverage);
    }
}
