import clases.Persona;
import clases.CuentaBancaria;

public class Aplicacion {
    public static void main(String[] args) {
        // 1. Crear 3 instancias de Persona
        Persona max = new Persona("Max", 30);
        Persona jake = new Persona("Jake", 25);
        Persona pia = new Persona("Pia", 30);

        // 2. Crear 3 instancias de CuentaBancaria asociadas a cada persona
        CuentaBancaria cuentaMax = new CuentaBancaria(100, max);
        CuentaBancaria cuentaJake = new CuentaBancaria(150, jake);
        CuentaBancaria cuentaPia = new CuentaBancaria(300, pia);

        // 3. Movimientos en la cuenta de Max
        System.out.println("\n--- Movimientos de Max ---");
        cuentaMax.depositar(50);
        System.out.println("Saldo actual: " + cuentaMax.getSaldo());
        cuentaMax.retirar(150);
        System.out.println("Saldo actual: " + cuentaMax.getSaldo());
        // Intentar retirar más de lo que tiene
        cuentaMax.retirar(300);
        System.out.println("Saldo final: " + cuentaMax.getSaldo());

        // 4. Movimientos en la cuenta de Jake
        System.out.println("\n--- Movimientos de Jake ---");
        cuentaJake.depositar(10);
        System.out.println("Saldo actual: " + cuentaJake.getSaldo());
        cuentaJake.retirar(300);
        System.out.println("Saldo actual: " + cuentaJake.getSaldo());
        // Intentar retirar más de lo que tiene
        cuentaJake.retirar(500);
        System.out.println("Saldo final: " + cuentaJake.getSaldo());

        // 5. Mostrar información de todas las cuentas usando método estático
        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}