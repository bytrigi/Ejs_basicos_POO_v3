package e3;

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
        float sumaNotas = 0;
        for (int i = 0; i < tamanho; i++) {
            sumaNotas += alumnos[i].getGrade();
        }
        float media = 0;
        media = sumaNotas / tamanho;
        System.out.printf("La nota media del grupo es: %.2f", media);
    }

}
