package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    // Atributos privados
    private double saldo;
    private Persona titular;
    private int numeroCuenta;

    // Atributo estático (común a todas las instancias) - variable de clase
    public static ArrayList<CuentaBancaria> listaCuentasBancarias = new ArrayList<>();

    // Constructor
    public CuentaBancaria(double saldo, Persona titular) {
        this.saldo = saldo;
        this.titular = titular;

        // Generar número de cuenta aleatorio de 6 dígitos
        Random numeroAleatorio = new Random();
        this.numeroCuenta = 100000 + numeroAleatorio.nextInt(900000); // 100000 - 999999

        // Agregar esta cuenta a la lista estática
        listaCuentasBancarias.add(this);
    }

    // Getters y Setters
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

    // Método para depositar
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito de: " + monto + " realizado con éxito");
        } else {
            System.out.println("El monto a depositar debe ser positivo");
        }
    }

    // Método para retirar
    public void retirar(double monto) {
        if (monto > 0 && this.saldo >= monto) {
            this.saldo -= monto;
            System.out.println("Retiro de: " + monto + " realizado con éxito");
        } else if (monto <= 0) {
            System.out.println("El monto a retirar debe ser positivo");
        } else {
            System.out.println("Fondos insuficientes");
        }
    }

    // Método para mostrar información de la cuenta (incluye titular)
    public void despliegaInformacion() {
        System.out.println("\n------------- Datos de la cuenta -------------");
        System.out.println("Número de cuenta: " + this.numeroCuenta);
        System.out.println("Saldo: " + this.saldo);
        System.out.println("Titular: " + this.titular.getNombre());
        System.out.println("------------------------------------------------");
        // También podríamos llamar a this.titular.despliegaInformacion() si se desea
    }

    // Método estático para imprimir información de todas las cuentas
    public static void imprimeInformacionDeTodasLasCuentas() {
        System.out.println("\n=== Información de todas las cuentas bancarias ===");
        if (listaCuentasBancarias.isEmpty()) {
            System.out.println("No hay cuentas registradas.");
        } else {
            for (CuentaBancaria cuenta : listaCuentasBancarias) {
                cuenta.despliegaInformacion();
            }
        }
    }
}