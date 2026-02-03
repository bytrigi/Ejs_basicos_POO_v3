package e4;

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
        float maxima = 0;
        int posAlumno = 0;
        for (int i = 0; i < tamanho; i++) {
            if (alumnos[i].getGrade() >= maxima) {
                maxima = alumnos[i].getGrade();
                posAlumno = i;
            }
        }
        System.out.println("Alumno con la nota mas alta: " + alumnos[posAlumno].getName());
    }

}
