package org.example;


import com.google.gson.Gson;
import org.example.Model.Monedas;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

import static org.example.Service.MonedasService.conversion;


public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner entrada = new Scanner(System.in);
        int salida = 2;
        String moneda_Destino = "";
        String moneda_A_Cambio = "";
        double valor_importe;
        while (salida != 0) {
            System.out.println("*********************************************");
            System.out.println("Sea Bienvenido al conversor de Moneda \n ");


            System.out.println(" 1) Dolar [USD] ====> Pesos Colombianos [COP] ");
            System.out.println(" 2) Pesos Colombianos [COP] ====> Dolar [USD] ");
            System.out.println(" 3) Euros [EUR] ====> Pesos Colombianos [COP]");
            System.out.println(" 4) Pesos Colombianos ====> Euros [EUR] ");
            System.out.println(" 0) Salir. \n ");

            System.out.println("Digite un número  para realizar la conversion ");
            salida = entrada.nextInt();
            System.out.println("*********************************************");
            switch (salida) {
                case 1:
                    moneda_Destino = "USD";
                    moneda_A_Cambio = "COP";
                    System.out.println(" Ingrese el valor que dese a convertir  ");
                    valor_importe = entrada.nextDouble();
                    conversion(moneda_Destino,moneda_A_Cambio,valor_importe);
                    break;
                case 2:
                    moneda_Destino = "COP";
                    moneda_A_Cambio = "USD";
                    System.out.println(" Ingrese el valor que desea a convertir  ");
                    valor_importe = entrada.nextDouble();
                    conversion(moneda_Destino,moneda_A_Cambio,valor_importe);
                    break;

                case 3:
                    moneda_Destino = "EUR";
                    moneda_A_Cambio = "COP";
                    System.out.println(" Ingrese el valor que dese a convertir  ");
                    valor_importe = entrada.nextDouble();
                    conversion(moneda_Destino,moneda_A_Cambio,valor_importe);
                    break;

                case 4:
                    moneda_Destino = "COP";
                    moneda_A_Cambio = "EUR";
                    System.out.println(" Ingrese el valor que dese a convertir  ");
                    valor_importe = entrada.nextDouble();
                    conversion(moneda_Destino,moneda_A_Cambio,valor_importe);
                    break;
                case 0:
                    break;

                default:
                    moneda_Destino = "";
                    moneda_A_Cambio = "";
                    System.out.println("No has ingresado ninguna de las opciones del 1 al 4  ó Salir 0. ");

     }



 }

        System.out.println("salio del sistema");

    }




}