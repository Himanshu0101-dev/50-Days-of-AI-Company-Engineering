import java.util.PriorityQueue

class Solution {
    fun realTimeDeliveryETA(
        n: Int,
        roads: Array<IntArray>,
        source: Int
    ): IntArray {

        val graph = Array(n) { mutableListOf<Pair<Int, Int>>() }

        for (road in roads) {
            val u = road[0]
            val v = road[1]
            val time = road[2]

            graph[u].add(Pair(v, time))
            graph[v].add(Pair(u, time))
        }

        val dist = IntArray(n) { Int.MAX_VALUE }
        dist[source] = 0

        val pq = PriorityQueue<Pair<Int, Int>>(compareBy { it.second })
        pq.offer(Pair(source, 0))

        while (pq.isNotEmpty()) {
            val (node, currTime) = pq.poll()

            if (currTime > dist[node]) continue

            for ((next, travelTime) in graph[node]) {
                val newTime = currTime + travelTime

                if (newTime < dist[next]) {
                    dist[next] = newTime
                    pq.offer(Pair(next, newTime))
                }
            }
        }

        return dist
    }
}
