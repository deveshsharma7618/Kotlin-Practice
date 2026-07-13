package beginner

//fun main(){
//    // Read only list
//    val readOnlyShapes = listOf("triangle", "square", "circle")
//    println(readOnlyShapes)
//    println("The first item in the list is: ${readOnlyShapes.first()}")
//    println("The last item in the list is: ${readOnlyShapes.last()}")
//    println("This list has ${readOnlyShapes.count()} items")
//    println("circle" in readOnlyShapes)
//// [triangle, square, circle]
//
//// Mutable list with explicit type declaration
//    val shapes: MutableList<String> = mutableListOf("triangle", "square", "circle")
//    println(shapes)
//// [triangle, square, circle]
//    shapes.add("pentagon")
//    println(shapes)
//// [triangle, square, circle, pentagon]
//
//// Remove the first "pentagon" from the list
//    shapes.remove("pentagon")
//    println(shapes)
//// [triangle, square, circle]
//    println(shapes[0])
//
//
//}

//
//fun main(){
//    // Read-only set
//    val readOnlyFruit = setOf("apple", "banana", "cherry", "cherry")
//// Mutable set with explicit type declaration
//    val fruit: MutableSet<String> = mutableSetOf("apple", "banana", "cherry", "cherry")
//
//    println(readOnlyFruit)
//    println("This set has ${readOnlyFruit.count()} items")
//// [apple, banana, cherry]
//    fruit.add("dragonfruit")    // Add "dragonfruit" to the set
//    println(fruit)              // [apple, banana, cherry, dragonfruit]
//
//    fruit.remove("apple") // Remove "dragonfruit" from the set
//    println(fruit)              // [apple, banana, cherry]
//
//}
//
//fun main(){
//    // Read-only map
//    val readOnlyJuiceMenu = mapOf("apple" to 100, "kiwi" to 190, "orange" to "100", "devesh" to 10.323)
//    println(readOnlyJuiceMenu)
//// {apple=100, kiwi=190, orange=100, devesh=10.323}
//
//// Mutable map with explicit type declaration
//    val juiceMenu: MutableMap<String, Int> = mutableMapOf("apple" to 100, "kiwi" to 190, "orange" to 100)
//    println(juiceMenu)
//// {apple=100, kiwi=190, orange=100}
//
//    println(readOnlyJuiceMenu.keys)
//// [apple, kiwi, orange]
//    println(readOnlyJuiceMenu.values)
//// [100, 190, 100]
//
//    println(readOnlyJuiceMenu.containsKey("kiwi"))
//// true
//
//    println("This map has ${readOnlyJuiceMenu.count()} key-value pairs")
//// This map has 4 key-value pairs
//}

//fun main() {
//    val greenNumbers = listOf(1, 4, 23)
//    val redNumbers = listOf(17, 2)
//    // Write your code here
//
//    println("Total Numbers : ${greenNumbers.count() + redNumbers.count() }")
//
//}

//fun main() {
//    val SUPPORTED = setOf("HTTP", "HTTPS", "FTP")
//    val requested = "smtp"
//    val isSupported = requested.uppercase() in SUPPORTED // Write your code here
//    println("Support for ${requested.uppercase()}: $isSupported")
//}

fun main() {
    val number2word = mapOf<Int, String>( 1 to "One", 2 to "Two", 3 to "Three")// Write your code here
    val n = 2
    println("$n is spelled as '${number2word[n]}'")
}

