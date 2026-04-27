public class MainGateway {

    public static void main(String[] args) {

        // 🔶 UPCASTING (Payment reference, objek EWallet & CreditCard)
        Payment[] payments = new Payment[] {
                new EWallet(),      // 🔶 WARNA KUNING: Upcasting ke Payment
                new CreditCard()    // 🔶 WARNA KUNING: Upcasting ke Payment
        };

        for (Payment p : payments) {

            // Polimorfisme berjalan di sini
            p.process(100000);

            // DOWNCASTING dengan instanceof
            if (p instanceof EWallet) {

                // 🔶 WARNA KUNING: Downcasting dari Payment ke EWallet
                EWallet ew = (EWallet) p;

                ew.inputPin();
            }
        }
    }
}
