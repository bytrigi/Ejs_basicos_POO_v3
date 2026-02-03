package e5;

import java.util.Scanner;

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
        Scanner sc = new Scanner(System.in);
        String inputName = "null";
        System.out.print("Introduce un nombre: ");
        inputName = sc.nextLine();
        int posAlumno = 0;
        for (int i = 0; i < tamanho; i++) {
            if (alumnos[i].getName().equalsIgnoreCase(inputName)){
                posAlumno = i;
            }
        }
        if (alumnos[posAlumno].getName().equalsIgnoreCase(inputName)){
            System.out.println("Nota: " + alumnos[posAlumno].getGrade());
        }else {
            System.out.println("No existe ningun alumno con ese nombre");
        }
    }
}
