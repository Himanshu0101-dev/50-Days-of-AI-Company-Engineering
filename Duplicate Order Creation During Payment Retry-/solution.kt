data class Order(
    val orderId: String,
    val userId: String
)

class OrderService {

    private val processedRequests = mutableMapOf<String, Order>()

    @Synchronized
    fun createOrder(
        requestId: String,
        userId: String,
        orderId: String
    ): Order {

        // Return existing order if already processed
        processedRequests[requestId]?.let {
            return it
        }

        // Simulate order creation
        val order = Order(orderId, userId)

        processedRequests[requestId] = order

        return order
    }
}

fun main() {
    val service = OrderService()

    val firstAttempt = service.createOrder(
        "REQ123",
        "USER1",
        "ORDER100"
    )

    val retryAttempt = service.createOrder(
        "REQ123",
        "USER1",
        "ORDER100"
    )

    println(firstAttempt)
    println(retryAttempt)
}
