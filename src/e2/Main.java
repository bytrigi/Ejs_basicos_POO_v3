package e2;

public class Main {
    public static void main(String[] args) {
        Alumno arrayAlumnos[] = new Alumno[5];
        arrayAlumnos[0] = new Alumno("Martin", 3);
        arrayAlumnos[1] = new Alumno("Sergio", 2);
        arrayAlumnos[2] = new Alumno("Agustin", 1);
        arrayAlumnos[3] = new Alumno("Johan", 0);
        arrayAlumnos[4] = new Alumno("Adrian", 9);

        Alumno.mostrarDatos(arrayAlumnos, 5);

    }


}