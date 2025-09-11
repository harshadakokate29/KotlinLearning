open class BankAccount(
    val accountHolderName: String,   // public by default in Kotlin
    internal val bankName: String,   // internal variable
    private var balance: Double      // private variable
) {

    // protected function to show balance
    protected fun showBalance() {
        println("Account Holder: $accountHolderName")
        println("Bank: $bankName")
        println("Balance: $balance")
    }
}
class SavingsAccount(
    accountHolderName: String,
    bankName: String,
    balance: Double
) : BankAccount(accountHolderName, bankName, balance) {

    // Public method to access protected showBalance()
    fun displayAccountDetails() {
        showBalance()
    }
}

fun main() {
    val acc = SavingsAccount("Harshada Kokate", "Bank Of Badoda", 5000.75)
    acc.displayAccountDetails()
}