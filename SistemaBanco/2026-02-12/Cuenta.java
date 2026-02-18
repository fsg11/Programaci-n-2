public abstract class Cuenta {

    private final String numeroCuenta; 
    private String titular;
    private double saldo; 
    private String fechaApertura; 
    private String estado; // Un String "ACTIVA" o "BLOQUEADA" en vez de un Enum

    public Cuenta(String numero, String titular, double saldoInicial, String fecha) {

        if (numero.length() != 10) {
            System.out.println("Error: El numero debe tener 10 digitos");
        }
        this.numeroCuenta = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.fechaApertura = fecha;
        this.estado = "ACTIVA";
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            if (estado.equals("CERRADA")) {
                System.out.println("La cuenta esta cerrada, no se puede");
            } else {
                this.saldo += cantidad;
                System.out.println("Se deposito: " + cantidad);
            }
        } else {
            System.out.println("Cantidad invalida");
        }
    }

    // Retirar queda abstracto para que las hijas lo hagan a su modo
    public abstract void retirar(double cantidad);

    public abstract void corteMensual();

    public void imprimirDatos() {
        System.out.println("\n--- Datos de la Cuenta ---");
        System.out.println("Num: " + numeroCuenta + " | Titular: " + titular);
        System.out.println("Saldo actual: " + saldo);
        System.out.println("Estado: " + estado);
    }

    // Getters y setters (solo lectura para numeroCuenta)
    public String getNumeroCuenta() { return numeroCuenta; }

    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public String getFechaApertura() { return fechaApertura; }
    public void setFechaApertura(String fechaApertura) { this.fechaApertura = fechaApertura; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}