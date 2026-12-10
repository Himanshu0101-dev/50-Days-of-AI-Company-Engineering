import java.util.*

class Solution {
    data class Request(
        val id: Int,
        val arrival: Long,
        val tokens: Long
    )

    data class Running(
        val finishTime: Long,
        val id: Int
    )

    fun gpuBatchCompletionTimes(
        arrivalTime: LongArray,
        tokens: LongArray,
        k: Int
    ): LongArray {

        val n = arrivalTime.size
        val result = LongArray(n)

        val running = PriorityQueue<Running>(
            compareBy<Running> { it.finishTime }
        )

        val waiting: Queue<Request> = LinkedList()

        for (i in 0 until n) {
            val currentArrival = arrivalTime[i]

            while (running.isNotEmpty() &&
                running.peek().finishTime <= currentArrival) {

                val finished = running.poll()
                result[finished.id] = finished.finishTime

                if (waiting.isNotEmpty()) {
                    val req = waiting.poll()

                    val finish =
                        finished.finishTime + req.tokens

                    running.add(
                        Running(finish, req.id)
                    )
                }
            }

            val req = Request(i, currentArrival, tokens[i])

            if (running.size < k) {
                running.add(
                    Running(
                        currentArrival + tokens[i],
                        i
                    )
                )
            } else {
                waiting.offer(req)
            }
        }

        while (running.isNotEmpty()) {
            val finished = running.poll()
            result[finished.id] = finished.finishTime

            if (waiting.isNotEmpty()) {
                val req = waiting.poll()

                val finish =
                    finished.finishTime + req.tokens

                running.add(
                    Running(finish, req.id)
                )
            }
        }

        return result
    }
}
