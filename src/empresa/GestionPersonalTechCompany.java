package empresa;

import java.util.Scanner;

public class GestionPersonalTechCompany {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Ingrese el nombre del empleado: ");
            String nombreEmpleado =  sc.nextLine();
            System.out.println("Ingrese edad del empleado: ");
            int edadEmpleado =  Integer.parseInt(sc.nextLine());
            System.out.println("Ingrese salario base del empleado: ");
            double salarioEmpleado = Double.parseDouble(sc.nextLine());

            Empleado e1 = new Empleado(nombreEmpleado, edadEmpleado, salarioEmpleado);

            System.out.println("Ingrese nombre del gerente: ");
            String nombreGerente =  sc.nextLine();
            System.out.println("Ingrese edad del gerente: ");
            int edadGerente =  Integer.parseInt(sc.nextLine());
            System.out.println("Ingrese salario base del gerente: ");
            double salarioGerente = Double.parseDouble(sc.nextLine());
            System.out.println("Ingrese número de empleados a cargo del gerente: ");
            int numeroEmpleados = Integer.parseInt(sc.nextLine());

            Gerente g1 = new Gerente(nombreGerente, edadGerente, salarioGerente, numeroEmpleados);

            System.out.println("Ingrese nombre del practicante: ");
            String nombrePracticante =  sc.nextLine();
            System.out.println("Ingrese edad del practicante: ");
            int edadPracticante =  Integer.parseInt(sc.nextLine());
            System.out.println("Ingrese salario base del practicante: ");
            double salarioPracticante = Double.parseDouble(sc.nextLine());
            System.out.println("Ingrese número de practicantes: ");
            int numeroPracticantes = Integer.parseInt(sc.nextLine());

            Practicante p1 = new Practicante(nombrePracticante, edadPracticante, salarioPracticante, numeroPracticantes);


            System.out.println(e1.toString());
            System.out.println(g1.toString());
            System.out.println(p1.toString());


            Persona[] personas = new Persona[] {e1,g1};
            for(Persona p : personas){
                System.out.println(p.describir());
                System.out.println("Pago= " +p.calcularPago());
            }

            System.out.println("Ingrese bono para el empleado: ");
            double bonoE = Double.parseDouble(sc.nextLine());
            System.out.println("Pago empleado con bono: " + e1.calcularPago(bonoE));

            System.out.println(g1.trabajar());
            System.out.println("Ingrese horas trabajadas del gerente: ");
            int horasG =  Integer.parseInt(sc.nextLine());
            System.out.println(g1.trabajar(horasG));

            System.out.println(p1.trabajar());
            System.out.println("Ingrese horas de practica del Practicante: ");
            int horasP =  Integer.parseInt(sc.nextLine());
            System.out.println(p1.trabajar(horasP));

            System.out.println("Ingrese bono variable para el gerente: ");
            double bonoVar =  Double.parseDouble(sc.nextLine());
            System.out.println("Ingrese bono de liderazgo para el gerente: ");
            double bonoLider = Double.parseDouble(sc.nextLine());
            System.out.println("Pago gerente con sus respectivos bonos: " + g1.calcularPago(bonoVar, bonoLider));


            System.out.println(((Reportable)e1).generarReporte());
            System.out.println("¿Gerente implementa un reporte? " + (g1 instanceof Reportable));
        }
    }
}