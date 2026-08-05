public class Simulador2 {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco Universitario");

        Cliente cliente1 = new Cliente("Ana Lopez", "1001");
        Cliente cliente2 = new Cliente("Carlos perez", "1002");
        Cliente cliente3 = new Cliente("Maria gomez",  "1003");

        CuentaBancaria cuenta1 = new CuentaBancaria("1001", cliente1, 2000.0);
        CuentaBancaria cuenta2 = new CuentaBancaria("1002", cliente2, 1200.0);
        CuentaBancaria cuenta3 = new CuentaBancaria("1003", cliente3, 500.0);
        
        banco.registrarCuenta(cuenta1); 
        banco.registrarCuenta(cuenta2); 
        banco.registrarCuenta(cuenta3);

        Tarjeta tarjeta1 = new Tarjeta("TAR-001", "1234", cuenta1);
        Tarjeta tarjeta2 = new Tarjeta("TAR-002", "2345", cuenta2);
        Tarjeta tarjeta3 = new Tarjeta("TAR-003", "3456", cuenta3);
        
        banco.registrarTarjeta(tarjeta1);
        banco.registrarTarjeta(tarjeta2);
        banco.registrarTarjeta(tarjeta3);
        
        CajeroAutomatico cajero = new CajeroAutomatico(banco);
        System.out.println("PIN incorrecto:");
        System.out.println(cajero.autenticar("TAR-001", "0000"));
        
        System.out.println("\nIntentar retirar sin autenticación:");
        System.out.println(cajero.retirar(100));


        if (cajero.autenticar("TAR-001", "1234")) {
            System.out.println("Autenticación correcta");
            System.out.println(cajero.depositar(300.0));
            
            System.out.println("Transferencia de Ana a Maria");
            System.out.println(cajero.transferir("1003",700.0));

            cajero.cerrarSesion();
            
        } else {
            System.out.println("No se pudo autenticar la tarjeta 3");
        }
        
        if (cajero.autenticar("TAR-002","2345")) {
            System.out.println("retiro de Carlos");
            System.out.println(cajero.retirar(400.0));
            System.out.println("Transferencia de Carlos a Ana");
            System.out.println(cajero.transferir("1001",250.0));
            cajero.cerrarSesion();
        } else {
            System.out.println("No se pudo autenticar la tarjeta 3");
        }

        if (cajero.autenticar("TAR-003","3456")) {
            System.out.println("Intento de retiro");
            System.out.println(cajero.retirar(1500.0));
            cajero.cerrarSesion();
        }else {
            System.out.println("No se pudo autenticar la tarjeta 3");
        }

        System.out.println();
        System.out.println("Saldo Ana: " + cuenta1.getSaldo());
        System.out.println("Saldo Carlos: " + cuenta2.getSaldo());
        System.out.println("Saldo Maria: " + cuenta3.getSaldo());

        mostrarHistorial(cuenta1);
        mostrarHistorial(cuenta2);
        mostrarHistorial(cuenta3);
    }


    private static void mostrarHistorial(CuentaBancaria cuenta) {

        System.out.println("Historial de la cuenta " + cuenta.getNumero() + ":");

        for (Transaccion transaccion : cuenta.getHistorial()) {

            System.out.println("- " 
                    + transaccion.getTipo()
                    + " por "
                    + transaccion.getMonto()
                    + " el "
                    + transaccion.getFecha());
        }
    }
}

