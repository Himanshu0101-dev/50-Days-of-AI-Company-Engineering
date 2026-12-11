class Solution {

    fun reconcile(
        orders: Array<IntArray>,
        gateway: Array<IntArray>
    ): List<String> {

        val orderMap = HashMap<Int, Int>()
        val gatewayMap = HashMap<Int, Int>()

        for (o in orders) {
            orderMap[o[0]] = o[1]
        }

        for (g in gateway) {
            gatewayMap[g[0]] = g[1]
        }

        val result = mutableListOf<String>()

        for ((id, amount) in orderMap) {

            if (!gatewayMap.containsKey(id)) {
                result.add("MISSING_IN_GATEWAY:$id")
            } else if (gatewayMap[id] != amount) {
                result.add("AMOUNT_MISMATCH:$id")
            }
        }

        for ((id, _) in gatewayMap) {
            if (!orderMap.containsKey(id)) {
                result.add("MISSING_IN_ORDERS:$id")
            }
        }

        result.sort()
        return result
    }
}
