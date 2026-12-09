class Solution {
    fun countInvalidRecommendations(
        recommendations: Array<Triple<Int, Int, Double>>
    ): Int {

        var invalidCount = 0

        for ((userId, productId, score) in recommendations) {
            if (userId <= 0 ||
                productId <= 0 ||
                score < 0.0 ||
                score > 1.0) {
                invalidCount++
            }
        }

        return invalidCount
    }
}
