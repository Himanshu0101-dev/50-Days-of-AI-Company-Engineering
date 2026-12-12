class Solution {
    fun findRootCause(logs: Array<String>): String {
        val frequency = mutableMapOf<String, Int>()

        for (log in logs) {
            if (log.startsWith("ERROR ")) {
                val errorMessage = log.substring(6)

                frequency[errorMessage] =
                    frequency.getOrDefault(errorMessage, 0) + 1
            }
        }

        var maxCount = 0
        var rootCause = ""

        for ((error, count) in frequency) {
            if (count > maxCount) {
                maxCount = count
                rootCause = error
            }
        }

        return rootCause
    }
}
