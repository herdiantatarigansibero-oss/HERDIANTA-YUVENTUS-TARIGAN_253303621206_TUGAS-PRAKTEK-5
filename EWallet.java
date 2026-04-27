public class EWallet extends Payment {

    // OVERRIDE method process
    @Override
    public void process(int amount) {
        System.out.println("Memotong saldo E-Wallet sebesar Rp " + amount + "... Suksess!");
    }

    // Method khusus EWallet
    public void inputPin() {
        System.out.println("Memasukkan 6 digit PIN E-Wallet...");
    }
}
