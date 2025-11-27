public class Main {
    public static void main(String[] args) {

        Account acc = new Account("John Doe", 500, "123456");

        try {
            acc.transfer(1000);
        } catch (NotEnoughMoneyException e) {
            System.out.println("Transfer error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Other exception occurred.");
        } finally {
            System.out.println("Current balance: " + acc.getBalance());
        }
    }
}
