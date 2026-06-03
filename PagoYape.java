public class PagoYape implements MetodoPago {

    @Override
    public void pagar(double monto) {
        System.out.println("Pago realizado con Yape: S/ " + monto);
    }
}
