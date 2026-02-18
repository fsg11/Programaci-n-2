public class CuentaCorriente extends Cuenta {

    public double limiteSobregiro = 500000.0;
    public double cuotaManejo = 15000.0;
    public double porcentajeInteres = 0.02; // 2%

    public CuentaCorriente(String numero, String titular, double saldoInicial, String fecha) {
        super(numero, titular, saldoInicial, fecha);
        
        // Validar que el saldo inicial no sea más negativo que el sobregiro
        if (getSaldo() < -limiteSobregiro) {
            System.out.println("Error: Saldo inicial excede el sobregiro");
        }
    }

    @Override
    public void retirar(double monto) {
        // Validación básica de estado
        if (getEstado().equals("CERRADA") || getEstado().equals("BLOQUEADA")) {
            System.out.println("No se puede retirar, cuenta no activa");
            return;
        }

        // Logica de sobregiro si el saldo resultante es menor a -500.000
        if ((getSaldo() - monto) < -limiteSobregiro) {
            System.out.println("No puedes retirar esa cantidad, pasas el limite de sobregiro");
        } else {
            setSaldo(getSaldo() - monto);
            System.out.println("Retiro exitoso. Saldo actual: " + getSaldo());
        }
    }

        @Override
    public void corteMensual() {
        if (getEstado().equals("ACTIVA")) {
            // Primero quita la comision fija
            setSaldo(getSaldo() - cuotaManejo);
            System.out.println("Se cobro la cuota de 15 mil");

            // Si la cuenta está en rojo cobra el 2% sobre la deuda
            if (getSaldo() < 0) {
                double deudaInteres = getSaldo() * porcentajeInteres; 
                // Si saldo es -100, suma el 2% de deuda (-2), quedando en -102
                setSaldo(getSaldo() + deudaInteres); 
                System.out.println("Cobro de intereses por sobregiro: " + deudaInteres);
            }
        }
 
    }

    public void verInfoCorriente() {
        super.imprimirDatos();
        System.out.println("Limite de deuda: " + limiteSobregiro);
    }
}