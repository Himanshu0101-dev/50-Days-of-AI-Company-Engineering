class Solution {
    fun detectHallucination(documents: Array<String>, answer: String): String {
        val docWords = mutableSetOf<String>()

        for (doc in documents) {
            val words = doc.lowercase()
                .replace(Regex("[^a-z0-9 ]"), " ")
                .split(Regex("\\s+"))
                .filter { it.isNotEmpty() }

            docWords.addAll(words)
        }

        val answerWords = answer.lowercase()
            .replace(Regex("[^a-z0-9 ]"), " ")
            .split(Regex("\\s+"))
            .filter { it.isNotEmpty() }

        for (word in answerWords) {
            if (word !in docWords) {
                return "HALLUCINATED"
            }
        }

        return "VALID"
    }
}
