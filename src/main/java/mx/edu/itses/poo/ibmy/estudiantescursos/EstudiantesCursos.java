package mx.edu.itses.poo.ibmy.estudiantescursos;
public class EstudiantesCursos {

    public static void main(String[] args) {
        Student s = new Student("Benja","MOYI06",9.2);
        Student s2 = new Student("Fer","FER09",9.7);
        Curse c = new Curse();
        c.lista(s);
        System.out.println("________________");
        c.lista(s2);
        System.out.println("________________");
        c.Prom(s,s2);
    }
    
}
