package beginner
//
//fun main(){
////    val d: Int
////    val check = true
////
////    if (check) {
////        d = 1
////    } else {
////        d = 2
////    }
////
////    println(d)
////// 1
////
////    val a = 1
////    val b = 2
////
////    println(if (a > b) a else b) // Returns a value: 2
////
////    val obj = "1"
////
////    when (obj) {
////        // Checks whether obj equals to "1"
////        "1" -> {
////            println("One")
////            println("Hello")
////        }
////        // Checks whether obj equals to "Hello"
////        "Hello" -> println("Greeting")
////
////        "1" -> println("You")
////
////        // Default statement
////        else -> println("Unknown")
////    }
////// Greeting
////
////    val trafficLightState = "Red" // This can be "Green", "Yellow", or "Red"
////
////    val trafficAction = when {
////        trafficLightState == "Green" -> "Go"
////        trafficLightState == "Yellow" -> "Slow down"
////        trafficLightState == "Red" -> "Stop"
////        else -> "Malfunction"
////    }
////
////    println(trafficAction)
//    // Stop
//
//
//
//    val obj = "Hello"
//
//    val result = when (obj) {
//        // If obj equals "1", sets result to "one"
//        "1" -> "One"
//        // If obj equals "Hello", sets result to "Greeting"
//        "Hello" -> {
//            println("Hello")
//            "Greeting"
//        }
//        // Sets result to "Unknown" if no previous condition is satisfied
//        else -> "Unknown"
//    }
//    println(result)
//
//}
//
//import kotlin.random.Random
//
//fun main() {
//    val firstResult = Random.nextInt(6)
//    val secondResult = Random.nextInt(6)
//    // Write your code here
//
//    if(firstResult == secondResult) {
//        println("You win since $firstResult and $secondResult are same.")
//    }else{
//        println("You lost $firstResult and $secondResult are different.")
//    }
//
//}

//fun main() {
//    print("Enter you choice : ")
//    val button = readln()
//
//    println(
//        // Write your code here
//        when (button) {
//            "A" -> "Yes"
//            "B" -> "No"
//            "X" -> "Menu"
//            "Y" -> "Nothing"
//            else -> "There is no such button"
//        }
//    )
//}


//fun main(){
//    for (number in 1..5) {
//        // number is the iterator and 1..5 is the range
//        print(number)
//    }
//
//    val cakes = mapOf("carrot" to 1, "cheese" to 2, "chocolate" to 3)
//
//    for (cake in cakes) {
//        println("Yummy, it's a ${cake.key} cake!")
//    }
//
//    var cakesEaten = 0
//    var cakesBaked = 0
//    while (cakesEaten < 3) {
//        println("Eat a cake")
//        cakesEaten++
//    }
//    do {
//        println("Bake a cake")
//        cakesBaked++
//    } while (cakesBaked < cakesEaten)
//
//    do {
//        println("Bake a cake")
//        cakesBaked++
//    } while (cakesBaked < cakesEaten)
//}

//fun main() {
//    var pizzaSlices = 0
//    // Start refactoring here
//    for (i in 1..7) {
//        pizzaSlices++
//        println("There's only $pizzaSlices slice/s of pizza :(")
//    }
//    pizzaSlices++
//
//    // End refactoring here
//    println("There are $pizzaSlices slices of pizza. Hooray! We have a whole pizza! :D")
//}
//
//fun main(){
//    for(i in 1..100){
////        if(i%3==0 && i%5 == 0){
////            println("fizzbuzz")
////        }else if (i%3==0){
////            println("fizz")
////        }else if (i%5==0){
////            println("buzz")
////        }else{
////            println(i)
////        }
//        println(
//            when{
//                i%3 == 0 && i%5 == 0 -> "fizzbuzz"
//                i%3 == 0 -> "fizz"
//                i%5 == 0 -> "buzz"
//                else -> "$i"
//            }
//        )
//    }
//}
//
//fun main(){
//    val words = listOf("dinosaur", "limousine", "magazine", "language")
//    for (word in words){
//        if(word.startsWith("l")){
//            println(word)
//        }
//    }
//}

