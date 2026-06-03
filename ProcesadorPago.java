public class ProcesadorPago {

    private MetodoPago metodo;

    public void setMetodo(MetodoPago metodo) {
        this.metodo = metodo;
    }

    public void realizarPago(double monto) {
        metodo.pagar(monto);
    }
}
