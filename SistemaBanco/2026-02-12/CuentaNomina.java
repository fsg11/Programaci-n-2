public class CuentaNomina extends Cuenta {

    public int mesesSinNomina = 0;
    public boolean recibioNominaEsteMes = false;
    public double comisionFaltaNomina = 8000.0;

    public CuentaNomina(String numero, String titular, double saldoInicial, String fecha) {
        super(numero, titular, saldoInicial, fecha);
    }

    public void depositarSueldo(double cantidad) {
        if (cantidad > 0) {
            setSaldo(getSaldo() + cantidad);
            this.recibioNominaEsteMes = true; // Marcamos que ya cumplio este mes
            System.out.println("Se deposito sueldo de: " + cantidad);
        }
    }

    @Override
    public void retirar(double monto) {
        // y solo valida que el saldo no quede en cero o que la cuenta este activa
        if (getEstado().equals("ACTIVA")) {
            if (monto <= getSaldo()) {
                setSaldo(getSaldo() - monto);
                System.out.println("Retiro exitoso");
            } else {
                System.out.println("No tienes tanto saldo (en nomina no hay sobregiro)");
            }
        } else {
            System.out.println("Cuenta bloqueada o cerrada");
        }
    }

    @Override
    public void corteMensual() {
        if (getEstado().equals("ACTIVA")){

            if (recibioNominaEsteMes == false) {
                // Si no le pagaron, le quitan 8.000 y sumamos un mes de castigo
                setSaldo(getSaldo() - comisionFaltaNomina);
                mesesSinNomina++;
                System.out.println("No recibiste nomina: multa de 8000 cobrada");
            } else {
                // Si le pagaron, reseteamos el contador de meses seguidos
                mesesSinNomina = 0;
            }
            // Reseteamos la bandera para el proximo mes
            recibioNominaEsteMes = false;
            
            // El estudiante mete el aviso de conversion aqui mismo
            if (mesesSinNomina >= 3) {
                System.out.println("Ya llevas 3 meses sin nomina, ya puedes pasar a Corriente");
            }
        }
    }

    public CuentaCorriente pasarACuentaCorriente() {
        if (mesesSinNomina < 3) {
            System.out.println("Todavia no puedes convertir la cuenta");
            return null;
        }
        System.out.println("Convirtiendo cuenta a corriente...");
        // Crea la nueva cuenta usando los datos de esta
        CuentaCorriente nueva = new CuentaCorriente(this.getNumeroCuenta(), this.getTitular(), this.getSaldo(), this.getFechaApertura());
        return nueva;
    }
}
