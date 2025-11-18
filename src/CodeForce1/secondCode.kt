package CodeForce1

fun main() {
    val a = readLine()!!
    val b = readLine()!!
    println(a.zip(b) { x, y -> if (x == y) '0' else '1' }.joinToString(""))
}