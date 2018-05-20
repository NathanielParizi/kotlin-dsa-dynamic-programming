fun rob(houses: IntArray): Long {
    var previous = 0L
    var best = 0L
    for (value in houses) {
        val next = maxOf(best, previous + value)
        previous = best
        best = next
    }
    return best
}
fun minimumCoins(coins: IntArray, amount: Int): Int {
    require(amount >= 0 && coins.all { it > 0 })
    val best = IntArray(Math.addExact(amount, 1)) { -1 }
    best[0] = 0
    for (i in 1..amount) for (coin in coins) {
        if (coin <= i && best[i-coin] >= 0) {
            val count = best[i-coin] + 1
            if (best[i] < 0 || count < best[i]) best[i] = count
        }
    }
    return best[amount]
}
fun lcs(a: String, b: String): Int {
    if (a.length < b.length) return lcs(b,a)
    val row = IntArray(b.length+1)
    for (c in a) {
        var diagonal = 0
        for (j in 1..b.length) {
            val old = row[j]
            row[j] = if (c == b[j-1]) diagonal+1 else maxOf(old,row[j-1])
            diagonal = old
        }
    }
    return row.last()
}

fun main() {
    println(rob(intArrayOf(2,7,9,3,1)))
}
