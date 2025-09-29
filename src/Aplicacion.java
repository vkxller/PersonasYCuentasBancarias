import clases.Persona;
import clases.CuentaBancaria;

public class Aplicacion {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO APLICACIÓN BANCARIA ===\n");

        //Crecion de tres instancias de la clase Persona
        System.out.println("Creando personas titulares...");
        Persona persona1 = new Persona("Ana Rodrigue z", 28);
        Persona persona2 = new Persona("Luis Martinez", 35);
        Persona persona3 = new Persona("Sofía Hernandez", 42);

        System.out.println("Personas creadas exitosamente.\n");

        //Crecion de tres instancias de la clase CuentaBancaria asociadas a las personas creadas
        System.out.println("Creando cuentas bancarias...");
        CuentaBancaria cuenta1 = new CuentaBancaria(1000.0, persona1);
        CuentaBancaria cuenta2 = new CuentaBancaria(2500.0, persona2);
        CuentaBancaria cuenta3 = new CuentaBancaria(500.0, persona3);

        System.out.println("Cuentas bancarias creadas exitosamente.\n");

        // Realizar operaciones de depósito y retiro en las cuentas
        System.out.println("=== REALIZANDO OPERACIONES BANCARIAS ===");

        //Operaciones en cuenta1
        System.out.println("\n--- Operaciones en cuenta de " + persona1.getNombre() + " ---");
        cuenta1.depositar(750.50);
        cuenta1.retirar(300.25);
        cuenta1.depositar(1200.0);
        cuenta1.retirar(2500.0); // Esta operación debería fallar

        //Operaciones en cuenta2
        System.out.println("\n--- Operaciones en cuenta de " + persona2.getNombre() + " ---");
        cuenta2.retirar(1000.0);
        cuenta2.depositar(350.75);
        cuenta2.retirar(500.0);
        cuenta2.depositar(200.0);

        //Operaciones en cuenta3
        System.out.println("\n--- Operaciones en cuenta de " + persona3.getNombre() + " ---");
        cuenta3.depositar(1000.0);
        cuenta3.retirar(750.0);
        cuenta3.depositar(300.0);
        cuenta3.retirar(200.0);

        System.out.println("\n=== OPERACIONES COMPLETADAS ===\n");

        //Imprimir el saldo actual de cada cuenta bancaria
        System.out.println("=== SALDOS ACTUALES DE LAS CUENTAS ===");
        System.out.println("Saldo de " + cuenta1.getTitular().getNombre() + ": $" + cuenta1.getSaldo());
        System.out.println("Saldo de " + cuenta2.getTitular().getNombre() + ": $" + cuenta2.getSaldo());
        System.out.println("Saldo de " + cuenta3.getTitular().getNombre() + ": $" + cuenta3.getSaldo());

        System.out.println("\n=== INFORMACIÓN DETALLADA DE TODAS LAS CUENTAS ===");

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();

        System.out.println("\n=== APLICACIÓN FINALIZADA ===");
    }
}