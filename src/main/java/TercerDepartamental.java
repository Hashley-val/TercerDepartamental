import java.util.Scanner;

public class TercerDepartamental
{
    static Scanner sc = new Scanner (System.in);
    static String[] alumnos;
    static String[] materias;
    static double[][] calificaciones;
    static double[] promedios;
    static int numAlumnos = 0;
    static int numMaterias = 0;
    public static void main(String a[])
        {
            System.out.println("===============================");
            System.out.println(" EXAMEN TERCER DEPARTAMENTAL");
            System.out.println("===============================");
            System.out.println("");
            System.out.println("Alumno: Romero Ramirez Valery Hashley");
            System.out.println("Boleta: 2026090031");
            System.out.println("Grupo: 3IM10");
            System.out.println("Proyecto: Sistema de control de calificaciones escolares");

            configurarSistema();
            ejecutarMenu();
        }

    private static void configurarSistema()
    {
        System.out.println("===============================");
        System.out.println("     CONFIGURACIÓN SISTEMA     ");
        System.out.println("===============================");

        do
        {
            System.out.println("Número de Alumnos");
            numAlumnos = leerEntero();
            if(numAlumnos <= 0)
            {
                System.out.println("Error: El número de alumnos debe ser mayor que cero.");
            }
        }
        while (numAlumnos <= 0);
            do
            {
                System.out.print("Número de materias: ");
                numMaterias = leerEntero();
                if (numMaterias <= 0)
                {
                    {
                        System.out.println("Error: El número de materias debe ser mayor que cero.");
                    }
                }
            }
            while (numMaterias <= 0);

        alumnos = new String[numAlumnos];
        materias = new String[numMaterias];
        calificaciones = new double[numAlumnos][numMaterias];
        promedios = new double[numAlumnos];

        for (int j = 0; j < numMaterias; j++)
        {
            System.out.print("Nombre de la materia " + (j + 1) + ": ");
            materias[j] = sc.nextLine();
        }
        System.out.println(" ");
        System.out.println(" Configuración realizada correctamente.");
        System.out.println("========================================");
        System.out.println(" ");

    }

    private static int leerEntero()
    {
        while (true)
        {
            try
            {
                return Integer.parseInt(sc.nextLine().trim());
            }
            catch (NumberFormatException e)
            {
                System.out.print("Error: Ingresa un número entero: ");
            }
        }
    }

    private static void ejecutarMenu()
    {

    }


}
