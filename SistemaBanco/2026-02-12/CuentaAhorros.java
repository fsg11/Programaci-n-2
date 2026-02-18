public class CuentaAhorros extends Cuenta {

    // Se usan doubles fijos, es mas facil de leer
    public double saldoMinimo = 100000.0;
    public double interesMensual = 0.003; // Representa el 0.3% (3.6% anual / 12)

    public CuentaAhorros(String numero, String titular, double saldoInicial, String fecha) {
        // Se llama al constructor de arriba
        super(numero, titular, saldoInicial, fecha);
        
        if (saldoInicial < saldoMinimo) {
            System.out.println("Aviso: El saldo es menor al minimo de 100k");
        }
    }

    @Override
    public void retirar(double monto) {
        // Se valida el estado primero
        if (getEstado().equals("BLOQUEADA") || getEstado().equals("CERRADA")) {
            System.out.println("No se puede retirar, cuenta no activa");
            return;
        }

        // Regla del saldo mínimo con un IF simple
        if ((getSaldo() - monto) < saldoMinimo) {
            System.out.println("Error: No puedes retirar tanto, debes dejar 100 mil");
        } else if (monto <= 0) {
            System.out.println("Monto invalido");
        } else {
            setSaldo(getSaldo() - monto);
            System.out.println("Retiro de " + monto + " exitoso");
        }
    }

    @Override
    public void corteMensual() {
        // Solo sumamos interes si esta activa
        if (getEstado().equals("ACTIVA")) {
            double ganancia = getSaldo() * interesMensual;
            setSaldo(getSaldo() + ganancia);
            System.out.println("Se sumaron intereses: " + ganancia);
        }
    }

    public void mostrarTodo() {
        super.imprimirDatos();
        System.out.println("Tipo: Ahorros");
        System.out.println("Interes que maneja: 0.3% mensual");
    }
}

