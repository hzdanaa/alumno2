class Alumno {

    String matricula;
    String nombre;
    String carrera;
    double promedio;

    public Alumno(String m, String n, String c, double p) {

        matricula = m;
        nombre = n;
        carrera = c;
        promedio = p;
    }

    public void mostrarFicha() {

        System.out.println(matricula);
        System.out.println(nombre);
        System.out.println(carrera);
        System.out.println(promedio);
    }

    public void estaAprobado() {

        if (promedio >= 6) {

            System.out.println("Aprobado");

        } else {

            System.out.println("Reprobado");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Alumno a1 = new Alumno("2025", "Dana", "Redes", 9);
        Alumno a2 = new Alumno("2026", "Luis", "Contaduria", 5);

        a1.mostrarFicha();
        a1.estaAprobado();

        System.out.println();

        a2.mostrarFicha();
        a2.estaAprobado();
    }
}