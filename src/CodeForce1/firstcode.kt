package CodeForce1

fun main(args: Array<String>) {
    val input = readLine()!!.trim().split(" ").map { it.toInt() }
    val input1 = input.toSet().size
    println( 4  -input1)

}