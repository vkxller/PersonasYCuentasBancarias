package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    //Atributos de una cuenta bancaria
    private double saldo;
    private Persona titular;
    private int numeroCuenta;

    //Atributo estático para almacenar todas las cuentas creadas
    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    //Constructor lo que recibe el metodo  y lo guardamos en el atributos
    public CuentaBancaria(double saldoInicial, Persona titular) {
        this.saldo = saldoInicial;
        this.titular = titular;
        this.numeroCuenta = generarNumeroCuenta();
        listaDeCuentasBancarias.add(this);
    }

    private int generarNumeroCuenta() {
        Random random = new Random();
        return 100000 + random.nextInt(900000); //Genera numero de 6 digitos entre 100000 y 999999.
    }

    //Getters y Setters de los atributos


    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public static ArrayList<CuentaBancaria> getListaDeCuentasBancarias() {
        return listaDeCuentasBancarias;
    }


    //Metodos de movimientos.
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Deposito exitoso. Nuevo saldo:  $" + saldo);
        } else {
            System.out.println("Error: El monto a depositar debe ser positivo.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0) {
            if (saldo >= monto) {
                saldo -= monto;
                System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
            } else {
                System.out.println("Error: Fondos insuficientes. Saldo actual: $" + saldo);
            }
        } else {
            System.out.println("Errror: El monto a retirar debe ser positivo.");
        }
    }

    //Informacion de la cuenta bancaria y su titular
    public void despliegaInformacion() {
        System.out.println("\n=== INFORMACION DE LA CUENTA ===");
        System.out.println("Numero de cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
        System.out.println("=== INFORMACION DEL TITULAR ===");
        titular.despliegaInformacion();
        System.out.println("===============================");
    }
    //Informacion de todas las cuentas bancarias creadas
    public static void imprimeInformacionDeTodasLasCuentas() {
        System.out.println("\n*** LISTADO DE TODAS LAS CUENTAS BANCARIAS ***");
        if (listaDeCuentasBancarias.isEmpty()) {  //Verifica si hay cuentas en la lista
            System.out.println("No hay cuentas bancarias registradas."); //Si no
        } else {
            for (int i = 0; i < listaDeCuentasBancarias.size(); i++) {  //Si hay, recorre la lista e imprime la informacion de cada cuenta
                CuentaBancaria cuenta = listaDeCuentasBancarias.get(i);
                System.out.println("\n--- Cuenta #" + (i + 1) + " ---");
                cuenta.despliegaInformacion();
            }
        }
        System.out.println("*** TOTAL DE CUENTAS: " + listaDeCuentasBancarias.size() + "***");
    }
}