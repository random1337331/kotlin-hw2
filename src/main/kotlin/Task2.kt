fun main() {
    println("VK Pay (10000): ${calculateCommission(transferAmount = 10000)} руб.")
    println("Mastercard (50000, ранее 0): ${calculateCommission("Mastercard", 0, 50000)} руб.")
    println("Mastercard (10000, ранее 75000): ${calculateCommission("Mastercard", 75000, 10000)} руб.")
    println("Maestro (20000, ранее 70000): ${calculateCommission("Maestro", 70000, 20000)} руб.")
    println("Visa (1000): ${calculateCommission("Visa", 0, 1000)} руб.")
    println("Мир (10000): ${calculateCommission("Мир", 0, 10000)} руб.")
    println("Превышение лимита VK Pay: ${calculateCommission("VK Pay", 35000, 10000)}")
}

fun calculateCommission(
    cardType: String = "VK Pay",
    previousTransfers: Int = 0,
    transferAmount: Int
): Int {
    if (cardType == "VK Pay") {
        if (transferAmount > 15_000 || previousTransfers + transferAmount > 40_000) {
            println("Превышен лимит переводов для VK Pay")
            return -1
        }
    } else {
        if (transferAmount > 150_000 || previousTransfers + transferAmount > 600_000) {
            println("Превышен лимит переводов по карте")
            return -1
        }
    }

    return when (cardType) {
        "VK Pay" -> 0
        "Mastercard", "Maestro" -> {
            if (previousTransfers + transferAmount <= 75_000) {
                0
            } else {
                val excess = if (previousTransfers >= 75_000) {
                    transferAmount
                } else {
                    previousTransfers + transferAmount - 75_000
                }
                (excess * 0.006 + 20).toInt()
            }
        }
        "Visa", "Мир" -> {
            val commission = (transferAmount * 0.0075).toInt()
            if (commission < 35) 35 else commission
        }
        else -> {
            println("Неизвестный тип карты")
            -1
        }
    }
}
