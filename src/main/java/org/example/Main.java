package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Programar una función que permita calcular
        //el salario básico de un analista de datos de SURA
        //en contrato de prácticas


        //1. Calcular las cesantías

        //2. Calcular los intereses de las cesantías

        //3. Calcular la prima de servicios

        //4. Calcular las vacaciones


        //Paso 1, simulando el cliente para pedir datos

        Scanner leer = new Scanner(System.in);

        System.out.print("Digita el nombre completo del empleado 🍄: ");
        String nombres = leer.nextLine();

        System.out.print("Digita el número de documento del empleado: ");
        String documento = leer.nextLine();

        System.out.print("Correo del empleado: ");
        String correo = leer.nextLine();

        System.out.print("Digita la dirección del empleado: ");
        String direccion = leer.nextLine();

        System.out.print("Número de cuenta: ");
        String numeroCuenta = leer.nextLine();

        System.out.print("Digita el salario mensual del empleado: ");
        Double salMensual = leer.nextDouble();

        System.out.print("Digita las horas extras trabajadas: ");
        Double horasExtra = leer.nextDouble();

        System.out.print("Digita el valro de las horas extra: ");
        Integer valorHoraExtra = leer.nextInt();


        //LLAMANDO O SUBSCRIBIENDO CONTRATOS CON LAS FUNCIONES

        //Llamando a calcular cesantias
        Double cesantias = calcular_cesantias(salMensual, 360);

        //Llamando a calcular intereses de las cesantias
        Double interesesCesantias = calcula_intereses_cesantias(salMensual);

        //Llamando a caluclar prima de servicios
        Double primaServicios = calcular_prima_servicios(salMensual, 360);

        //Llamando a calcular vacaciones
        Double vacaciones = calcular_vacaciones(salMensual);


    //SALIDAS
        System.out.println("Cesantías: $"+ cesantias);
        System.out.println("Intereses de cesantías: $"+ interesesCesantias);
        System.out.println("Prima de servicios: $"+ primaServicios);
        System.out.println("Vacaciones: $"+vacaciones);

        Double totalLiquidacion= cesantias+interesesCesantias+primaServicios+vacaciones;
        System.out.println("\nTotal: $"+ totalLiquidacion);
    }

    //FABRICA DE FUNCIONES

    public static Double calcular_cesantias (Double salMensual, Integer diasTrabajados){
        Double cesantias= salMensual*(diasTrabajados/360);
        return cesantias;
    }

    public static Double calcula_intereses_cesantias(Double salMensual){
        Double intereses= salMensual+0.12;
        return intereses;
    }

    public static Double calcular_prima_servicios(Double salMensual, Integer diasTrabajados){
        Double prima= salMensual*(diasTrabajados/360);
        return prima;
    }

    public static Double calcular_vacaciones (Double salMensual){
        Double vacaciones= salMensual*0.5;
        return vacaciones;
    }

}