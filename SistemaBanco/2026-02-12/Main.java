public class Main {
    public static void main(String[] args) {
        System.out.println("--- PRUEBA DEL BANCO ---\n");

        CuentaAhorros ahorro = new CuentaAhorros("1234567890", "Juan Perez", 150000, "10/01/2024");
        CuentaCorriente corriente = new CuentaCorriente("0987654321", "Maria Lopez", 20000, "15/02/2024");
        CuentaNomina nomina = new CuentaNomina("1122334455", "Pedro Gomez", 50000, "01/03/2024");

        ahorro.imprimirDatos();
        corriente.imprimirDatos();
        nomina.imprimirDatos();

        System.out.println("\n--- PROBANDO RETIROS Y DEPOSITOS ---\n");
        
        // Probar retiro en ahorros (debe fallar si baja de 100k)
        ahorro.retirar(60000); 
        
        // Deposito normal en ahorro
        ahorro.depositar(20000);

        // Probar sobregiro en corriente
        corriente.retirar(100000);

        // En nomina depositamos el sueldo para que no nos cobren multa
        nomina.depositarSueldo(100000);

        System.out.println("\n--- SIMULANDO CORTE DEL MES 1 ---\n");
        ahorro.corteMensual();
        corriente.corteMensual();
        nomina.corteMensual();

        System.out.println("\n--- SIMULANDO 3 MESES SIN SUELDO EN NOMINA ---\n");
        // Mes 2
        nomina.corteMensual();
        // Mes 3
        nomina.corteMensual();
        // Mes 4
        nomina.corteMensual();

        System.out.println("\n--- PROBANDO CONVERSION DE NOMINA A CORRIENTE ---\n");
        // Se intenta pasar la cuenta de nomina a corriente porque ya pasaron 3 meses
        CuentaCorriente nuevaCuenta = nomina.pasarACuentaCorriente();
        
        if (nuevaCuenta != null) {
            System.out.println("\n--- La cuenta se convirtio con exito! ---\n");
            nuevaCuenta.imprimirDatos();
            // Probamos que la nueva cuenta si deje sobregirar
            nuevaCuenta.retirar(200000);
        } else {
            System.out.println("\n--- No se pudo convertir todavia ---\n");
        }

        System.out.println("\n--- FIN DE LAS PRUEBAS ---");
    }
}
