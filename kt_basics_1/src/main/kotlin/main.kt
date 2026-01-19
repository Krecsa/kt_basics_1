fun main() {
    val amount = 1000.0
    val commission = 0.0075 // Комиссия 0.75%
    val commissionMinRub = 35.0
    val calculatedCommission = amount * commission
    val resultCommission = if (calculatedCommission > commissionMinRub) {
        calculatedCommission
    } else {
        commissionMinRub
    }
    println(resultCommission)
}