import java.util.*;

public class CuentaBancariaDinamica {
    double saldo = 0;

    public void Deposito(double dinero) {
        if (dinero > 0) {
            saldo = saldo + dinero;
            System.out.println("Deposito Exitoso! Tu saldo actual es: " + saldo);
        } else {
            System.out.println("La cantidad a depositar debe ser mayor a 0.");
        }
    }

    // Método para consultar el saldo
    public void VerSaldo() {
        System.out.println("Tu saldo actual es: $" + saldo);
    }

    // Método para retirar dinero validando fondos disponibles
    public void Retiro(double dinero) {
        if (dinero <= 0) {
            System.out.println("La cantidad a retirar debe ser mayor a 0.");
        } else if (dinero > saldo) {
            System.out.println("Fondos insuficientes. Tu saldo disponible es: $" + saldo);
        } else {
            saldo = saldo - dinero;
            System.out.println("Retiro Exitoso! Tu saldo restante es: $" + saldo);
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        CuentaBancariaDinamica miCuenta = new CuentaBancariaDinamica();

        // 1. Depositar
        System.out.println("Cuanto deseas ingresar a la cuenta?: ");
        double ingreso = teclado.nextDouble();
        miCuenta.Deposito(ingreso);

        // 2. Retirar
        System.out.println("\nCuanto deseas retirar de la cuenta?: ");
        double retiro = teclado.nextDouble();
        miCuenta.Retiro(retiro);

        // 3. Consultar saldo final
        System.out.println();
        miCuenta.VerSaldo();

        teclado.close();
    }
}
