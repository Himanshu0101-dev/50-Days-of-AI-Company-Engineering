class Solution {
    fun reconcilePayments(
        gateway: Array<String>,
        bank: Array<String>
    ): List<String> {

        val bankMap = HashMap<String, Int>()

        for (record in bank) {
            val parts = record.split(",")
            val txnId = parts[0]
            val amount = parts[1].toInt()
            bankMap[txnId] = amount
        }

        val result = mutableListOf<String>()

        for (record in gateway) {
            val parts = record.split(",")
            val txnId = parts[0]
            val amount = parts[1].toInt()

            if (!bankMap.containsKey(txnId)) {
                result.add("$txnId:MISSING_IN_BANK")
            } else if (bankMap[txnId] != amount) {
                result.add("$txnId:AMOUNT_MISMATCH")
            } else {
                result.add("$txnId:MATCHED")
            }
        }

        return result
    }
}
