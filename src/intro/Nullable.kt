package intro

fun main() {
    var neverNull: String = "This can't be null"
    // neverNull = null Compilation error
    var nullable: String? = "You can keep a null here"
    nullable = null
}