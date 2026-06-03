public class PagoPaypal implements MetodoPago {

    @Override
    public void pagar(double monto) {
        System.out.println("Pago realizado con PayPal: S/ " + monto);
    }
}
