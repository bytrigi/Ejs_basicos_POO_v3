package e2;

public class Alumno {
    private String name;
    private float grade;

    public float getGrade() {
        return grade;
    }

    public String getName() {
        return name;
    }

    public Alumno(String name, float grade){
        this.name = name;
        this.grade = grade;
    }

    public static void mostrarDatos(Alumno alumnos[], int tamanho){
        for (int i = 0; i < tamanho; i++) {
            if (alumnos[i].getGrade() >= 5){
                System.out.println("Nombre alumno: " + alumnos[i].getName());
                System.out.println("Nota: " + alumnos[i].getGrade());
                System.out.println("");
            }
        }

    }

}
