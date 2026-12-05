fun detectSyncFailures(
    warehouseInventory: IntArray,
    centralInventory: IntArray,
    threshold: Int
): List<Int> {

    val failedProducts = mutableListOf<Int>()

    for (i in warehouseInventory.indices) {
        if (kotlin.math.abs(
                warehouseInventory[i] - centralInventory[i]
            ) > threshold
        ) {
            failedProducts.add(i)
        }
    }

    return failedProducts
}

fun main() {
    val warehouseInventory = intArrayOf(100, 50, 80, 120)
    val centralInventory = intArrayOf(100, 45, 75, 140)
    val threshold = 10

    val result = detectSyncFailures(
        warehouseInventory,
        centralInventory,
        threshold
    )

    println(result)
}
