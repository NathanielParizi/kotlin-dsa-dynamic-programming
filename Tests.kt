object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        check(rob(intArrayOf(2,7,9,3,1)) == 12L)
        check(minimumCoins(intArrayOf(1,3,4),6) == 2)
        check(minimumCoins(intArrayOf(2),3) == -1)
        check(lcs("abcde","ace") == 3)
        println("Tests passed")
    }
}
