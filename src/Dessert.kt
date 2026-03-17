package pastryproject

interface Dessert  {
    fun Info()
    suspend fun Processing(n: Int)
}
