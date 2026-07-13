package beginner

//fun hello() {
//    return println("Hello, Devesh!")
//}
//
//fun sum(x: Int, y: Int): Int {
//    return x + y
//}
//
//fun printMessageWithPrefix(message: String, prefix: String = "Log") {
//    println("[$prefix] $message")
//}
//
//fun sum(x: Double, y: Double) = x + y
//
//// A list of registered usernames
//val registeredUsernames = mutableListOf("john_doe", "jane_smith")
//
//// A list of registered emails
//val registeredEmails = mutableListOf("john@example.com", "jane@example.com")
//
//fun registerUser(username: String, email: String): String {
//    // Early return if the username is already taken
//    if (username in registeredUsernames) {
//        return "Username already taken. Please choose a different username."
//    }
//
//    // Early return if the email is already registered
//    if (email in registeredEmails) {
//        return "Email already registered. Please use a different email."
//    }
//
//    // Proceed with the registration if the username and email are not taken
//    registeredUsernames.add(username)
//    registeredEmails.add(email)
//
//    return "User registered successfully: $username"
//}

//fun main() {
//    hello()
//    println(sum(1, 2))
//    printMessageWithPrefix(prefix = "Log", message = "Hello")
//    printMessageWithPrefix(message = "Hello")
//    printMessageWithPrefix("Hello", "Info")
//    println(sum(1.5, 2.5))
//
//
//    println(registerUser("john_doe", "newjohn@example.com"))
//    println(registerUser("new_user", "newuser@example.com"))
//}

//import kotlin.math.PI
//
//// Write your code here
//fun circleArea(radius: Int): Double {
//    return PI * radius * radius
//}
//
//fun circleArea(radius: Double): Double = PI * radius * radius
//
//fun intervalInSeconds(hours: Int = 0, minutes: Int = 0, seconds: Int = 0) =
//    ((hours * 60) + minutes) * 60 + seconds
//
//fun toSeconds(time: String): (Int) -> Int = when (time) {
//    "hour" -> { value -> value * 60 * 60 }
//    "minute" -> { value -> value * 60 }
//    "second" -> { value -> value }
//    else -> { value -> value }
//}
//
//
//fun main() {
//    println(circleArea(2))
//    println(circleArea(3.5))
//
//    println(intervalInSeconds(hours = 1, minutes =20, seconds = 15))
//    println(intervalInSeconds( minutes = 1, seconds = 25))
//    println(intervalInSeconds(hours = 2))
//    println(intervalInSeconds(minutes = 10))
//    println(intervalInSeconds(hours = 1, seconds =  1))
//
//    val upperCaseString = { text: String -> text.uppercase() }
//    println(upperCaseString("hello"))
//
//
//    val numbers = listOf(1, -2, 3, -4, 5, -6)
//
//    val positives = numbers.filter { x ->  x > 0 }
//
//    val isNegative = { x: Int -> x < 0 }
//    val negatives = numbers.filter(isNegative)
//
//    println(positives)
//// [1, 3, 5]
//    println(negatives)
//
//
//    val timesInMinutes = listOf(2, 10, 15, 1)
//    val min2sec = toSeconds("minute")
//    val totalTimeInSeconds = timesInMinutes.map(min2sec).sum()
//    println("Total time is $totalTimeInSeconds secs")
//    // Total time is 1680 secs
//// The initial value is zero.
//// The operation sums the initial value with every item in the list cumulatively.
//    println(listOf(1, 2, 3).fold(0, { x, item -> x + item })) // 6
//
//// Alternatively, in the form of a trailing lambda
//    println(listOf(1, 2, 5).fold(0) { x, item -> x * item })  // 6
//
//}

fun repeatN(n: Int, action: (x : String) -> String) {
    // Write your code here
    for (i in 1..n) {
        println(action("Hello $i"))
    }
}


fun main() {
    val actions = listOf("title", "year", "author")
    val prefix = "https://example.com/book-info"
    val id = 5
    val urls = actions.map { action ->
        println(action)
        "$prefix/$id/$action"
    }
    println(urls)

    repeatN(4){x ->
        println(x)
        "Hello $x"
    }

}
