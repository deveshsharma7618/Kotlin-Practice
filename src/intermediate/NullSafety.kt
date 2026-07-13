package intermediate
//
//fun printObjectType(obj: Any) {
//    when (obj) {
//        is Int -> println("It's an Integer with value $obj")
//        !is Double -> println("It's NOT a Double")
//        else -> println("Unknown type")
//    }
//}
//
//fun main() {
//    val myInt = 42
//    val myDouble = 3.14
//    val myList = listOf(1, 2, 3)
//
//    // The type is Int
//    printObjectType(myInt)
//    // It's an Integer with value 42
//
//    // The type is List, so it's NOT a Double.
//    printObjectType(myList)
//    // It's NOT a Double
//
//    // The type is Double, so the else branch is triggered.
//    printObjectType(myDouble)
//    // Unknown type
//
////    val a: String? = "Devesh"
////    val b = a as String
////
////    print(b)
//    val a: String? = null
//    val b = a as? String
//
//// Returns null value
//    print(b)
//// null
//
//    // Temperatures recorded over a week
//    val temperatures = listOf(15, 18, 21, 21, 19, 17, 16)
//
//// Find the highest temperature of the week
//    val maxTemperature = temperatures.maxOrNull()
//    println("Highest temperature recorded: ${maxTemperature ?: "No data"}")
//// Highest temperature recorded: 21
//
//// Find the lowest temperature of the week
//    val minTemperature = temperatures.minOrNull()
//    println("Lowest temperature recorded: ${minTemperature ?: "No data"}")
//// Lowest temperature recorded: 15
//
//    // Temperatures recorded over a week
//
//// Check if there was exactly one day with 30 degrees
//    val singleHotDay = temperatures.singleOrNull{ it == 30 }
//    println("Single hot day with 30 degrees: ${singleHotDay ?: "None"}")
//// Single hot day with 30 degrees: None
//
//}


//data class User(val name: String?)
//
//fun getNotificationPreferences(user: Any, emailEnabled: Boolean, smsEnabled: Boolean): List<String> {
//    val validUser = user as? User ?: return emptyList()
//    val userName = validUser.name ?: "Guest"
//    return  listOfNotNull("Email Notifications enabled for $userName".takeIf { emailEnabled }, "SMS Notifications enabled for $userName".takeIf { smsEnabled } )
//}
//
//fun main() {
//    val user1 = User("Alice")
//    val user2 = User(null)
//    val invalidUser = "NotAUser"
//
//    println(getNotificationPreferences(user1, emailEnabled = true, smsEnabled = false))
//    // [Email Notifications enabled for Alice]
//    println(getNotificationPreferences(user2, emailEnabled = false, smsEnabled = true))
//    // [SMS Notifications enabled for Guest]
//    println(getNotificationPreferences(invalidUser, emailEnabled = true, smsEnabled = true))
//    // []
//}


//data class Subscription(val name: String, val isActive: Boolean)
//
//fun getActiveSubscription(subscriptions: List<Subscription>): Subscription?{
//    return subscriptions.singleOrNull { it.isActive == true }
//}
//
//fun main() {
//    val userWithPremiumPlan = listOf(
//        Subscription("Basic Plan", false),
//        Subscription("Premium Plan", true)
//    )
//
//    val userWithConflictingPlans = listOf(
//        Subscription("Basic Plan", true),
//        Subscription("Premium Plan", true)
//    )
//
//    println(getActiveSubscription(userWithPremiumPlan))
//    // Subscription(name=Premium Plan, isActive=true)
//
//    println(getActiveSubscription(userWithConflictingPlans))
//    // null
//}
//
//data class User(val username: String, val isActive: Boolean)
//
//fun getActiveUsernames(users: List<User>): List<String> {
//    return users.mapNotNull { if (it.isActive) it.username else null }
//}
//
//fun main() {
//    val allUsers = listOf(
//        User("alice123", true),
//        User("bob_the_builder", false),
//        User("charlie99", true)
//    )
//
//    println(getActiveUsernames(allUsers))
//    // [alice123, charlie99]
//}


fun validateStock(requested: Int?, available: Int?): Int {
    // Write your code here
    requested ?: return  -1
    available ?: return -1
    if (requested < 0) return -1

    if(requested > available) return -1

    return available - requested
}

fun main() {
    println(validateStock(5,10))
    // 5
    println(validateStock(null,10))
    // -1
    println(validateStock(-2,10))
    // -1
}



















