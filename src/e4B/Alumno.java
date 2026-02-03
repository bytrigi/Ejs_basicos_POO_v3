package e4B;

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
        for (int i = 0; i < tamanho; i++) {
            if (alumnos[i].getGrade() >= maxima) {
                maxima = alumnos[i].getGrade();
            }
        }
        int contador = 1;
        for (int i = 0; i < tamanho; i++) {
            if (alumnos[i].getGrade() == maxima){
                System.out.printf("Alumno %d con la nota mas alta: %s\n", contador, alumnos[i].getName());
                contador++; // Ahora sí incrementa correctamente: 1, 2, 3...
            }
        }
    }
}
